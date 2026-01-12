package com.example.lab_4.service.impl;

import com.example.lab_4.dao.EmailForLogsDAO;
import com.example.lab_4.dto.EmailForLogsDTO;
import com.example.lab_4.service.EmailForLogsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmailForLogsServiceImpl implements EmailForLogsService {
    private final EmailForLogsDAO emailForLogsDAO;
    @Override
    public void insert(EmailForLogsDTO logDTO) {
        emailForLogsDAO.insert(logDTO);
    }

    @Override
    public List<EmailForLogsDTO> getAll() {
        return emailForLogsDAO.getAll();
    }

    @Override
    public EmailForLogsDTO getById(Long id) {
        return emailForLogsDAO.getById(id);
    }

    @Override
    public void delete(Long id) {
        emailForLogsDAO.delete(id);
    }

    @Override
    public void update(EmailForLogsDTO emailForLogsDTO) {
        emailForLogsDAO.update(emailForLogsDTO);
    }
}
