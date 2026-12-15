package com.prophub.service;

public interface EmailService {
    void sendSimpleEmail(String to, String subject, String body);
}
