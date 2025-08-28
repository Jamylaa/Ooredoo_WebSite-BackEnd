package tn.ooredoo.gestionformulaire.service;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import tn.ooredoo.gestionformulaire.models.BandeCommande;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;
    public void sendBandeCommandeToEmail(BandeCommande bande, String email) {
        if (email == null || email.isEmpty()) return;
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(email);
            helper.setSubject("Votre bande de commande");

            // Date actuelle formatée
            String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

            // Contenu HTML sans logo
            String htmlContent =
                    "<div style='font-family:Arial,sans-serif;max-width:600px;margin:auto;border:1px solid #eee;padding:20px;'>"
                            + "<h2 style='color:#e60000;'>Votre bande de commande</h2>"
                            + "<p style='color:#a600a6;'>Bonjour,</p>"
                            + "<p>Voici votre bande de commande reçue le <b>" + date + "</b> :</p>"
                            + "<table style='width:100%;border-collapse:collapse;background:#f9f9f9;'>"
                            + "<tr><td><b>ID</b></td><td>" + bande.getIdBC() + "</td></tr>"
                            + "<tr><td><b>Libellé</b></td><td>" + bande.getLibelle() + "</td></tr>"
                            + "<tr><td><b>Quantité</b></td><td>" + bande.getQuantite() + "</td></tr>"
                            + "<tr><td><b>Type Produit</b></td><td>" + bande.getTypeProduit() + "</td></tr>"
                            + "<tr><td><b>Prix Unitaire</b></td><td>" + bande.getPrixUnitaire() + "</td></tr>"
                            + "</table>"
                            + "<hr style='margin:30px 0;'>"
                            + "<p style='font-size:12px;color:#888;text-align:center;'>Ceci est un message automatique de Ooredoo.</p>"
                            + "</div>";

            helper.setText(htmlContent, true); // true = HTML
            mailSender.send(message);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}