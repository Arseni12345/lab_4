package com.example.lab_4.dao;

import com.example.lab_4.dto.EmailForLogsDTO;

import java.util.List;

public interface EmailForLogsDAO {
    void insert(EmailForLogsDTO logDTO);
    List<EmailForLogsDTO> getAll();
    EmailForLogsDTO getById(Long id);
    void delete(Long id);
    void update(EmailForLogsDTO emailForLogsDTO);
}
