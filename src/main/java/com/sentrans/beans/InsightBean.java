package com.sentrans.beans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.primefaces.model.charts.ChartData;
import org.primefaces.model.charts.line.LineChartDataSet;
import org.primefaces.model.charts.line.LineChartModel;
import org.primefaces.model.charts.line.LineChartOptions;
import org.primefaces.model.charts.optionconfig.legend.Legend;
import org.primefaces.model.charts.optionconfig.legend.LegendLabel;
import org.primefaces.model.charts.optionconfig.title.Title;

import com.sentrans.dao.InsightDAO;
import com.sentrans.metier.structure.Compagnie;
import com.sentrans.metier.users.AgentCompagnie;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class InsightBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private LoginBean loginBean;

    private InsightDAO insightDAO;

    private AgentCompagnie currentAdmin;
    private int compagnieId;

    private int totalReservations;
    private int totalVoyages;
    private int totalAgents;
    private int totalAgences;

    private LineChartModel lineModelWeek;
    private LineChartModel lineModelMonth;
    private LineChartModel lineModelYear;

    private LineChartModel lineModel;

    public InsightBean() {
    	this.insightDAO = new InsightDAO();
        // Ne rien initialiser ici qui dépende du login ou DAO
    }

    @PostConstruct
    public void init() {
        this.currentAdmin = (AgentCompagnie) loginBean.getConnectedPerson();

        if (currentAdmin != null && currentAdmin.getCompagnie() != null) {
            this.compagnieId = currentAdmin.getCompagnie().getId();

            Compagnie c = InsightDAO.GetCompagnieEagerly(compagnieId);
            this.totalAgences = c.getAgences().size();
            this.totalAgents = c.getAgentcompagnies().size();
            this.totalVoyages = c.getVoyages().size();
            this.totalReservations = 20; // Remplacer par DAO si besoin

            // Création des graphiques
            createLineModel();
            createLineModelWeek();
            createLineModelMonth();
            createLineModelYear();
        }
    }

    // -----------------------
    // Graphique statique (exemple)
    // -----------------------
    private void createLineModel() {
        lineModel = new LineChartModel();
        ChartData data = new ChartData();

        // Série 1 : Online
        LineChartDataSet online = new LineChartDataSet();
        online.setLabel("Online");
        online.setData(Arrays.asList(10, 25, 40, 30, 50));
        online.setFill(false);
        online.setBorderColor("rgba(75,192,192,1)");
        online.setTension(0.4);

        // Série 2 : Store
        LineChartDataSet store = new LineChartDataSet();
        store.setLabel("Store");
        store.setData(Arrays.asList(20, 15, 30, 35, 45));
        store.setFill(false);
        store.setBorderColor("rgba(255,99,132,1)");
        store.setTension(0.4);

        data.addChartDataSet(online);
        data.addChartDataSet(store);
        data.setLabels(Arrays.asList("Jan", "Feb", "Mar", "Apr", "May"));

        lineModel.setData(data);
        lineModel.setOptions(createOptions("Ventes mensuelles"));
    }

    // -----------------------
    // Ventes par semaine
    // -----------------------
    private void createLineModelWeek() {
        lineModelWeek = new LineChartModel();
        ChartData data = new ChartData();

        List<Object[]> ventes = insightDAO.getVentesParSemaine(compagnieId);
        List<Object> valeurs = new ArrayList<>();
        List<String> labels = new ArrayList<>();

        for (Object[] row : ventes) {
            Integer semaine = ((Number) row[0]).intValue();
            Long nombre = ((Number) row[1]).longValue();
            labels.add("S" + semaine);
            valeurs.add(nombre);
        }

        LineChartDataSet dataset = new LineChartDataSet();
        dataset.setLabel("Ventes hebdomadaires");
        dataset.setData(valeurs);
        dataset.setFill(false);
        dataset.setBorderColor("rgba(75,192,192,1)");
        dataset.setTension(0.3);

        data.addChartDataSet(dataset);
        data.setLabels(labels);

        lineModelWeek.setData(data);
        lineModelWeek.setOptions(createOptions("Ventes par semaine"));
    }

    // -----------------------
    // Ventes par mois
    // -----------------------
    private void createLineModelMonth() {
        lineModelMonth = new LineChartModel();
        ChartData data = new ChartData();

        List<Object[]> ventes = insightDAO.getVentesParMois(compagnieId);
        List<Object> valeurs = new ArrayList<>();
        List<String> labels = new ArrayList<>();

        for (Object[] row : ventes) {
            Integer mois = ((Number) row[0]).intValue();
            Long nombre = ((Number) row[1]).longValue();
            labels.add(getNomMois(mois));
            valeurs.add(nombre);
        }

        LineChartDataSet dataset = new LineChartDataSet();
        dataset.setLabel("Ventes mensuelles");
        dataset.setData(valeurs);
        dataset.setFill(false);
        dataset.setBorderColor("rgba(54,162,235,1)");
        dataset.setTension(0.3);

        data.addChartDataSet(dataset);
        data.setLabels(labels);

        lineModelMonth.setData(data);
        lineModelMonth.setOptions(createOptions("Ventes par mois"));
    }

    // -----------------------
    // Ventes par année
    // -----------------------
    private void createLineModelYear() {
        lineModelYear = new LineChartModel();
        ChartData data = new ChartData();

        List<Object[]> ventes = insightDAO.getVentesParAnnee(compagnieId);
        List<Object> valeurs = new ArrayList<>();
        List<String> labels = new ArrayList<>();

        for (Object[] row : ventes) {
            Integer annee = ((Number) row[0]).intValue();
            Long nombre = ((Number) row[1]).longValue();
            labels.add(String.valueOf(annee));
            valeurs.add(nombre);
        }

        LineChartDataSet dataset = new LineChartDataSet();
        dataset.setLabel("Ventes annuelles");
        dataset.setData(valeurs);
        dataset.setFill(false);
        dataset.setBorderColor("rgba(255,99,132,1)");
        dataset.setTension(0.3);

        data.addChartDataSet(dataset);
        data.setLabels(labels);

        lineModelYear.setData(data);
        lineModelYear.setOptions(createOptions("Ventes par année"));
    }

    // -----------------------
    // Utilitaires
    // -----------------------
    private LineChartOptions createOptions(String titre) {
        LineChartOptions options = new LineChartOptions();

        Title title = new Title();
        title.setDisplay(true);
        title.setText(titre);
        options.setTitle(title);

        Legend legend = new Legend();
        legend.setDisplay(true);
        LegendLabel legendLabels = new LegendLabel();
        legendLabels.setFontColor("#333");
        legend.setLabels(legendLabels);
        options.setLegend(legend);

        return options;
    }

    private String getNomMois(int mois) {
        return switch (mois) {
            case 1 -> "Janv";
            case 2 -> "Févr";
            case 3 -> "Mars";
            case 4 -> "Avr";
            case 5 -> "Mai";
            case 6 -> "Juin";
            case 7 -> "Juil";
            case 8 -> "Août";
            case 9 -> "Sept";
            case 10 -> "Oct";
            case 11 -> "Nov";
            case 12 -> "Déc";
            default -> "";
        };
    }

    // -----------------------
    // Getters
    // -----------------------
    public LineChartModel getLineModelWeek() { return lineModelWeek; }
    public LineChartModel getLineModelMonth() { return lineModelMonth; }
    public LineChartModel getLineModelYear() { return lineModelYear; }
    public LineChartModel getLineModel() { return lineModel; }

    public int getTotalReservations() { return totalReservations; }
    public int getTotalVoyages() { return totalVoyages; }
    public int getTotalAgents() { return totalAgents; }
    public int getTotalAgences() { return totalAgences; }

    public InsightDAO getInsightDAO() { return insightDAO; }
    public void setInsightDAO(InsightDAO insightDAO) { this.insightDAO = insightDAO; }
}
