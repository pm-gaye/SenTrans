package com.sentrans.utils;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class AgentEmailService {

    private Session createSession() {
        Properties props = new Properties();
        props.put("mail.smtp.host", "localhost");
        props.put("mail.smtp.port", "2525");
        props.put("mail.smtp.auth", "false");
        props.put("mail.smtp.starttls.enable", "false");
        return Session.getInstance(props);
    }

    public void sendMail(String to, String subject, String body) {
        try {
            Session session = createSession();
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("noreply@myapp.local"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject(subject);
            message.setText(body);

            Transport.send(message);
            System.out.println("Email sent (check FakeSMTP window).");
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
