package com.example.lab_4.email.impl;

import com.example.lab_4.dto.LogDTO;
import com.example.lab_4.email.EmailSender;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class SimpleEmailSender implements EmailSender {
    private final JavaMailSender emailSender;
    private final String msgTemplate = """
            Изменена сущность: %s;
            Действие: %s;
            Время изменения: %s;
            Измененные поля: %s.
            """;

    public void sendMessage(List<String> to, LogDTO logDTO) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("lab4@ssau.com");
        message.setSubject("Изменения в системе");
        message.setText(getMessage(logDTO));
        to.forEach(el -> {
            message.setTo(el);
            emailSender.send(message);
        });
    }

    public String getMessage(LogDTO logDTO) {
        return msgTemplate.formatted(logDTO.getEntity(),
                logDTO.getAction().getDescription(),
                logDTO.getChangeTime(),
                logDTO.getChangeAttributes());
    }
}
