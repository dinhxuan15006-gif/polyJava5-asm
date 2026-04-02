package edu.poly.asm.service;

public interface MailService {
    void send(String to, String subject, String body);
}
