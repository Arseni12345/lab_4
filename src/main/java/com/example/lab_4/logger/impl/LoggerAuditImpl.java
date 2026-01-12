package com.example.lab_4.logger.impl;

import com.example.lab_4.dao.EmailForLogsDAO;
import com.example.lab_4.dao.LogDAO;
import com.example.lab_4.dto.EmailForLogsDTO;
import com.example.lab_4.dto.LogDTO;
import com.example.lab_4.email.EmailSender;
import com.example.lab_4.enums.ActionEnum;
import com.example.lab_4.logger.LoggerAudit;
import com.example.lab_4.utils.ChangeChecker;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoggerAuditImpl implements LoggerAudit {
    private final LogDAO logDAO;
    private final EmailSender emailSender;
    private final EmailForLogsDAO emailForLogsDAO;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @SneakyThrows
    @Override
    public void create(String entityName, Object object) {
        LogDTO logDTO = LogDTO.builder()
                .entity(entityName)
                .action(ActionEnum.CREATE)
                .changeAttributes(objectMapper.writeValueAsString(object))
                .changeTime(LocalDateTime.now())
                .build();
        logDAO.insert(logDTO);

        emailSender.sendMessage(emailForLogsDAO.getAll().stream()
                .map(EmailForLogsDTO::getEmail)
                .toList(),
                logDTO);
    }

    @SneakyThrows
    @Override
    public <T> void update(String entityName, T oldObject, T newObject) {
        LogDTO logDTO = LogDTO.builder()
                .entity(entityName)
                .action(ActionEnum.UPDATE)
                .changeAttributes(objectMapper.writeValueAsString(ChangeChecker.check(oldObject, newObject, (Class<T>) oldObject.getClass())))
                .changeTime(LocalDateTime.now())
                .build();
        logDAO.insert(logDTO);

        emailSender.sendMessage(emailForLogsDAO.getAll().stream()
                        .map(EmailForLogsDTO::getEmail)
                        .toList(),
                logDTO);
    }

    @SneakyThrows
    @Override
    public void delete(String entityName, Long id) {
        LogDTO logDTO = LogDTO.builder()
                .entity(entityName)
                .action(ActionEnum.DELETE)
                .changeTime(LocalDateTime.now())
                .changeAttributes(objectMapper.writeValueAsString(List.of(id)))
                .build();
        logDAO.insert(logDTO);

        emailSender.sendMessage(emailForLogsDAO.getAll().stream()
                        .map(EmailForLogsDTO::getEmail)
                        .toList(),
                logDTO);
    }
}
