package com.sentrans.utils;

	import jakarta.mail.*;
	import jakarta.mail.internet.*;
	import java.util.Properties;

	public final class MailSender {
	    public static void send(String destEmail,String emailSubject, String emailbody) {
	        String host = "smtp.gmail.com";        // Serveur SMTP Gmail
	        String port = "587";                   // STARTTLS
	        final String username = "papamagg.pro@gmail.com";   // ton Gmail
	        final String password = "huze nwgl kkpy ldqm"; // le mot de passe d’application généré
			final String appPassword = password.replace(" ", "");
	        Properties props = new Properties();
	        props.put("mail.smtp.auth", "true");
	        props.put("mail.smtp.starttls.enable", "true");
	        props.put("mail.smtp.host", host);
	        props.put("mail.smtp.port", port);

	        Session session = Session.getInstance(props, new Authenticator() {
	            @Override
	            protected PasswordAuthentication getPasswordAuthentication() {
	                return new PasswordAuthentication(username, appPassword);
	            }
	        });

	        try {
	            Message message = new MimeMessage(session);
	            message.setFrom(new InternetAddress(username)); // l’expéditeur
	            message.setRecipients(Message.RecipientType.TO,
	                    InternetAddress.parse(destEmail)); // le destinataire
	            message.setSubject(emailSubject);
	            message.setText(emailbody);

	            Transport.send(message);
	            System.out.println("Email envoyé avec succès !");
	        } catch (MessagingException e) {
	            e.printStackTrace();
	        }
	    }
	}