package com.sentrans.beans;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.qrcode.QRCodeWriter;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.BarcodeQRCode;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.sentrans.dao.CompagnieDAO;
import com.sentrans.dao.GenericDAO;
import com.sentrans.dao.GenericDAOImpl;
import com.sentrans.dao.ReservationDAO;
import com.sentrans.metier.structure.Compagnie;
import com.sentrans.metier.users.AgentCompagnie;
import com.sentrans.metier.voyage.Bagage;
import com.sentrans.metier.voyage.Ticket;
import com.sentrans.metier.voyage.Voyage;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@SessionScoped
@Named
public class ReservationBean implements Serializable{
	
	private static final long serialVersionUID = 1L;

	@Inject
	private LoginBean loginBean;
	
	private List<Ticket> listDesTickets;
	private List<Voyage> listDesVoyages;

	private List<Ticket> selection ;
	
	private Ticket currentTicket = new Ticket();
	
	private boolean editMode;
	
	private StreamedContent ticketFile;
	
	
    private Ticket selectedTicket;
    
    private int selectedTicketId;
    private int selectedVoyagesId;

    private Compagnie compagnie;
    
    private String description;
    private StreamedContent qrCode;
    
    private Bagage bagage;
    
    private Voyage selectedVoyage;
	
    public ReservationBean() {
    	this.listDesTickets = new ArrayList<>();
    	this.bagage = new Bagage();
    	this.selection = new ArrayList<>();
    	selectedVoyage = new Voyage();
    }
	@PostConstruct
	public void init() {
		compagnie = CompagnieDAO.getCompagnieEagerly(((AgentCompagnie)loginBean.getConnectedPerson()).getCompagnie().getId());
		GenericDAO<Ticket> dao = new GenericDAOImpl<>(Ticket.class);
		listDesTickets = dao.findAll();
//		GenericDAO<Voyage> dao = new GenericDAOImpl<>(Voyage.class);
//		listDesTickets = dao.findAll();

		
//		AgentCompagnie currentAdmin = null;
//		if (loginBean.getConnectedPerson() != null) {
//			 currentAdmin = (AgentCompagnie)loginBean.getConnectedPerson();
//		}
//		listDesTickets = dao.getTicketsByCompagnie(currentAdmin.getCompagnie().getId());
	}
	
	public void edit(Ticket Ticket) {

	}
	
	public void detail(Ticket Ticket) {
		System.out.println("edit button clicked!");
	}
	public void delete(Ticket Ticket) {
		System.out.println("edit button clicked!");
	}
	
	public void prepareEdit(Ticket it) {
		editMode = true;
	}
	
	public void preparePrint(Ticket it) {
		System.out.println("iam about to print");
		this.selectedTicket = it;
        this.editMode = true;
        generatePdfTicket();
	}
	
	private void generatePdfTicket() {
	    try {
	        ByteArrayOutputStream baos = new ByteArrayOutputStream();
	        Document document = new Document(PageSize.A5, 36, 36, 50, 36);
	        PdfWriter writer = PdfWriter.getInstance(document, baos);
	        document.open();

	        // === POLICES ===
	        Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD, BaseColor.BLUE);
	        Font subtitleFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
	        Font textFont = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL);
	        Font boldFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);

	        // === LOGO (optionnel) ===
	        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
	        String baseUrl = ec.getRequestScheme() + "://" 
	                + ec.getRequestServerName() + ":" 
	                + ec.getRequestServerPort() 
	                + ec.getRequestContextPath();

	 // construit l’URL complète vers ton image servlet
	 String imageUrl = baseUrl + "/image/" + selectedTicket.getVoyage().getCompagnie().getImg();
	 
	        try {
	        	
	        	 HttpClient client = HttpClient.newHttpClient();
	        	    HttpRequest request = HttpRequest.newBuilder()
	        	            .uri(URI.create(imageUrl))
	        	            .GET()
	        	            .build();

	        	    HttpResponse<byte[]> response = client.send(request, HttpResponse.BodyHandlers.ofByteArray());

	        	    if (response.statusCode() == 200) {
	        	        byte[] imageBytes = response.body();
	        	        Image logo = Image.getInstance(imageBytes);
	        	        logo.scaleToFit(80, 80);
	        	        logo.setAlignment(Element.ALIGN_CENTER);
	        	        document.add(logo);
	        	    } else {
	        	    	
	        	    	System.out.println("Erreur HTTP lors du chargement du logo : " + response.statusCode());
	        	    }
	        } catch (Exception e) {
	            System.out.println("Logo non trouvé (optionnel).");
	        }

	        // === TITRE ===
	        Paragraph title = new Paragraph("🎟 TICKET DE VOYAGE", titleFont);
	        title.setAlignment(Element.ALIGN_CENTER);
	        title.setSpacingAfter(20);
	        document.add(title);

	        // === INFOS PRINCIPALES ===
	        PdfPTable table = new PdfPTable(2);
	        table.setWidthPercentage(100);
	        table.setSpacingBefore(10f);
	        table.setSpacingAfter(10f);
	        table.setWidths(new float[]{35f, 65f});

	        addRow(table, "Référence", "#" + String.valueOf(selectedTicket.getNumero()), boldFont, textFont);
	        addRow(table, "Client", selectedTicket.getOwnerName(), boldFont, textFont);
	        addRow(table, "Départ", selectedTicket.getVoyage().getItineraire().getVilleDep().getNom(), boldFont, textFont);
	        addRow(table, "Destination", selectedTicket.getVoyage().getItineraire().getVilleArr().getNom(), boldFont, textFont);
	        addRow(table, "Date", selectedTicket.getDate().toString(), boldFont, textFont);
	        addRow(table, "Prix", selectedTicket.getVoyage().getPrix() + " Fcfa", boldFont, textFont);

	        document.add(table);

	        // === CODE QR ===
	        String qrData = "Ticket: " + selectedTicket.getNumero() + "\n"
	                + "Client: " + selectedTicket.getOwnerName() + "\n"
	                + "Destination: " + selectedTicket.getVoyage().getItineraire().getVilleArr().getNom() + "\n"
	                + "Date: " + selectedTicket.getDate();

	        BarcodeQRCode qrCode = new BarcodeQRCode(qrData, 150, 150, null);
	        Image qrImage = qrCode.getImage();
	        qrImage.setAlignment(Element.ALIGN_CENTER);
	        qrImage.scaleToFit(120, 120);
	        document.add(qrImage);

	        // === MESSAGE FINAL ===
	        Paragraph note = new Paragraph("Merci d’avoir voyagé avec nous ✈️", subtitleFont);
	        note.setAlignment(Element.ALIGN_CENTER);
	        note.setSpacingBefore(20);
	        document.add(note);

	        document.close();

	        // === PRÉPARER LE FICHIER À TÉLÉCHARGER ===
	        InputStream stream = new ByteArrayInputStream(baos.toByteArray());
	        ticketFile = DefaultStreamedContent.builder()
	                .name("ticket_" + selectedTicket.getNumero() + ".pdf")
	                .contentType("application/pdf")
	                .stream(() -> stream)
	                .build();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	/** Ajoute une ligne dans le tableau avec style */
	private void addRow(PdfPTable table, String label, String value, Font labelFont, Font valueFont) {
	    PdfPCell cell1 = new PdfPCell(new Phrase(label, labelFont));
	    PdfPCell cell2 = new PdfPCell(new Phrase(value, valueFont));
	    cell1.setBorder(Rectangle.NO_BORDER);
	    cell2.setBorder(Rectangle.NO_BORDER);
	    cell1.setPadding(5);
	    cell2.setPadding(5);
	    table.addCell(cell1);
	    table.addCell(cell2);
	}

	
//	private void generatePdfTicket() {
//        try {
//            ByteArrayOutputStream baos = new ByteArrayOutputStream();
//            Document document = new Document(PageSize.A5, 36, 36, 50, 36);
//            PdfWriter.getInstance(document, baos);
//            document.open();
//
//            // --- STYLE ---
//            Font titleFont = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);
//            Font textFont = new Font(Font.FontFamily.HELVETICA, 12);
//
//            document.add(new Paragraph("🎟 Ticket de Voyage", titleFont));
//            document.add(new Paragraph("Référence : " + selectedTicket.getNumero(), textFont));
//            document.add(new Paragraph("Client : " + selectedTicket.getOwnerName(), textFont));
//            document.add(new Paragraph("Destination : " + selectedTicket.getVoyage().getItineraire().getVilleArr().getNom(), textFont));
//            document.add(new Paragraph("Date : " + selectedTicket.getDate(), textFont));
//            document.add(new Paragraph("Prix : " + selectedTicket.getVoyage().getPrix() + " Fcfa", textFont));
//
//            document.close();
//
//
//            InputStream stream = new ByteArrayInputStream(baos.toByteArray());
//            ticketFile = DefaultStreamedContent.builder()
//                    .name("ticket_" + selectedTicket.getNumero() + ".pdf")
//                    .contentType("application/pdf")
//                    .stream(() -> stream)
//                    .build();
//        } catch (Exception e) {
//            e.printStackTrace();
//        
//        }
//	}
	public void prepareAjout() {

        editMode = false;
	}
	
	public String getDeleteButtonText() {
		return selection.size() > 1 ? selection.size()+" selectionnes" : "supprimer";
	}
	
	public boolean hasSelection() {
		 return this.selection != null && !this.selection.isEmpty();
	}
	
	public void ajouter() {
		
		
	}
	public void enregistrer() {
		GenericDAO<Ticket> dao = new GenericDAOImpl<>(Ticket.class);
		GenericDAO<Bagage> daoBagage = new GenericDAOImpl<>(Bagage.class);
		selectedTicket = dao.findById(selectedTicketId);
		bagage.setTicket(selectedTicket);
		daoBagage.persist(bagage);
		
		try{
            String data = "Voyageur: " + selectedTicket.getVoyageur().getNom() + 
                          ", Poids: " + this.bagage.getPoid() + " kg";

            // Générer QR Code
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            var bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE, 200, 200);

            ByteArrayOutputStream pngOutput = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(bitMatrix, "PNG", pngOutput);

            qrCode = DefaultStreamedContent.builder()
                    .contentType("image/png")
                    .stream(() -> new ByteArrayInputStream(pngOutput.toByteArray()))
                    .build();

        } catch (WriterException | java.io.IOException e) {
            e.printStackTrace();
        }
	}
	public void supprimerSelection() {
		
	}

	public List<Ticket> getListDesTickets() {
		return listDesTickets;
	}

	public void setListDesTickets(List<Ticket> listDesTickets) {
		this.listDesTickets = listDesTickets;
	}

	public LoginBean getLoginBean() {
		return loginBean;
	}

	public void setLoginBean(LoginBean loginBean) {
		this.loginBean = loginBean;
	}

	public List<Ticket> getSelection() {
		return selection;
	}

	public void setSelection(List<Ticket> selection) {
		this.selection = selection;
	}

	public Ticket getCurrentTicket() {
		return currentTicket;
	}

	public void setCurrentTicket(Ticket currentTicket) {
		this.currentTicket = currentTicket;
	}

	public boolean isEditMode() {
		return editMode;
	}

	public void setEditMode(boolean editMode) {
		this.editMode = editMode;
	}
	public void prepareAjoutValise() {
		this.selectedTicket = null;
		this.bagage = null;
	}

	public Ticket getSelectedTicket() {
		return selectedTicket;
	}

	public void setSelectedTicket(Ticket selectedTicket) {
		this.selectedTicket = selectedTicket;
	}

	public StreamedContent getQrCode() {
		return qrCode;
	}

	public void setQrCode(StreamedContent qrCode) {
		this.qrCode = qrCode;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getSelectedTicketId() {
		return selectedTicketId;
	}

	public void setSelectedTicketId(int selectedTicketId) {
		this.selectedTicketId = selectedTicketId;
	}

	public Bagage getBagage() {
		return bagage;
	}

	public void setBagage(Bagage bagage) {
		this.bagage = bagage;
		
	}
	public List<Voyage> getListDesVoyages() {
		return listDesVoyages;
	}
	public void setListDesVoyages(List<Voyage> listDesVoyages) {
		this.listDesVoyages = listDesVoyages;
	}
	public int getSelectedVoyagesId() {
		return selectedVoyagesId;
	}
	public void setSelectedVoyagesId(int selectedVoyagesId) {
		this.selectedVoyagesId = selectedVoyagesId;
	}
	public Compagnie getCompagnie() {
		return compagnie;
	}
	public void setCompagnie(Compagnie compagnie) {
		this.compagnie = compagnie;
	}
	
	
	public Voyage getSelectedVoyage() {
		return selectedVoyage;
	}
	public void setSelectedVoyage(Voyage selectedVoyage) {
		this.selectedVoyage = selectedVoyage;
	}
	
	public void findCorrespondingTickets(){
		for(Voyage voyage : compagnie.getVoyages()) {
			if( selectedVoyagesId == voyage.getId()) {
				listDesTickets = ReservationDAO.getTicketsByIdVoyage(selectedVoyagesId);
			}
		}
	}
	public StreamedContent getTicketFile() {
		return ticketFile;
	}
	public void setTicketFile(StreamedContent ticketFile) {
		this.ticketFile = ticketFile;
	}

	
	
	
	
	


}
