package edu.poly.asm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import edu.poly.asm.service.MailService;
import jakarta.mail.internet.MimeMessage;

@Service
public class MailServiceImpl implements MailService {

    @Autowired
    private JavaMailSender sender;

    @Override
    public void send(String to, String subject, String body) {
        try {
            MimeMessage message = sender.createMimeMessage();
            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom("PolyShop <poly@fpt.edu.vn>");
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body, true);

            sender.send(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
