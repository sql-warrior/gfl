package com.gfl.logistics.service;

import com.gfl.logistics.model.contact;
import com.gfl.logistics.model.quote;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class emailService {

    @Autowired
    private JavaMailSender mailSender;

    // ===============================
    // 📧 ADMIN EMAIL (YOU RECEIVE)
    // ===============================
    public void sendQuoteEmail(quote quote) {

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            // ✅ Multiple recipients (optional)
            helper.setTo(new String[]{
                    "loads@grandfreightlogisticsllc.com"
                    // "manager@yourcompany.com"
            });

            helper.setSubject("🚛 New Freight Quote Request - ID #" + quote.getId());

            String htmlContent = buildAdminEmail(quote);

            helper.setText(htmlContent, true);

            mailSender.send(message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // ===============================
    // 📧 CUSTOMER EMAIL
    // ===============================
    public void sendCustomerConfirmation(quote quote) {

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(quote.getEmail());
            helper.setSubject("✅ Your Quote Request Has Been Received");

            String htmlContent = buildCustomerEmail(quote);

            helper.setText(htmlContent, true);

            mailSender.send(message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===============================
    // 🧱 ADMIN EMAIL TEMPLATE
    // ===============================
    private String buildAdminEmail(quote quote) {

        return
                headerSection() +

                        "<h2 style='color:#2c5364;'>New Quote Request</h2>" +

                        "<table style='border-collapse: collapse; width: 100%; font-family: Arial;'>"

                        + row("Quote ID", safe(quote.getId()))
                        + row("Submitted At", now())

                        + row("Name", quote.getName())
                        + row("Email", quote.getEmail())
                        + row("Phone", quote.getPhone())

                        + row("Pickup Location", quote.getPickup())
                        + row("Delivery Location", quote.getDelivery())

                        + row("Weight (lbs)", safe(quote.getWeight()))
                        + row("Equipment", quote.getEquipment())

                        + row("Details", quote.getDetails())

                        + "</table>" +

                        footerSection();
    }

    // ===============================
    // 🧱 CUSTOMER EMAIL TEMPLATE
    // ===============================
    private String buildCustomerEmail(quote quote) {

        return
                headerSection() +

                        "<h2>Dear " + safe(quote.getName()) + ",</h2>" +

                        "<p>Thank you for requesting a quote with <b>Grand Freight Logistics LLC</b>.</p>" +
                        "<p>We have received your request and our team will contact you shortly.</p>" +

                        "<h3>Your Request Summary:</h3>" +

                        "<table style='border-collapse: collapse; width: 100%; font-family: Arial;'>"

                        + row("Quote ID", safe(quote.getId()))
                        + row("Submitted At", now())

                        + row("Pickup", quote.getPickup())
                        + row("Delivery", quote.getDelivery())
                        + row("Weight", safe(quote.getWeight()) + " lbs")
                        + row("Equipment", quote.getEquipment())

                        + "</table>" +

                        "<br><p>We appreciate your business!</p>" +

                        footerSection();
    }

    // ===============================
    // 🧱 HEADER (LOGO + BRAND)
    // ===============================
    private String headerSection() {
        return
                "<div style='text-align:center; margin-bottom:20px;'>"
                        + "<h1 style='color:#f57c00;'>Grand Freight Logistics LLC</h1>"
                        // 👉 Replace with hosted logo later:
                        // + "<img src='https://yourdomain.com/logo.png' width='150'/>"
                        + "</div><hr>";
    }

    // ===============================
    // 🧱 FOOTER
    // ===============================
    private String footerSection() {
        return
                "<br><hr>" +
                        "<p style='font-size:12px;color:#777;'>"
                        + "Grand Freight Logistics LLC<br>"
                        + "Houston, TX<br>"
                        + "📞 (832) 616-9521<br>"
                        + "✉️ grandfreightlogs@gmail.com"
                        + "</p>";
    }

    // ===============================
    // 🧱 TABLE ROW BUILDER
    // ===============================
    private String row(String field, Object value) {
        return "<tr>" +
                "<td style='border:1px solid #ddd;padding:8px;background:#f9f9f9;'><b>" + field + "</b></td>" +
                "<td style='border:1px solid #ddd;padding:8px;'>" + safe(value) + "</td>" +
                "</tr>";
    }

    // ===============================
    // 🛡️ NULL SAFETY
    // ===============================
    private String safe(Object value) {
        return value != null ? value.toString() : "";
    }

    // ===============================
    // 🕒 TIMESTAMP FORMATTER
    // ===============================
    private String now() {
        return LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public void sendContactEmail(contact contact) {

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo("loads@grandfreightlogisticsllc.com");
            helper.setSubject("📩 New Contact Message");

            String htmlContent =
                    "<h2>New Contact Request</h2>" +

                            "<table style='border-collapse: collapse; width: 100%; font-family: Arial;'>"

                            + row("Name", contact.getName())
                            + row("Email", contact.getEmail())
                            + row("Phone", contact.getPhone())
                            + row("Message", contact.getMessage())

                            + "</table>";

            helper.setText(htmlContent, true);

            mailSender.send(message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}