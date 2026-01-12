package com.example.lab_4.dao.impl;

import com.example.jooq.tables.daos.EmailForLogsDao;
import com.example.lab_4.dao.EmailForLogsDAO;
import com.example.lab_4.dto.EmailForLogsDTO;
import com.example.lab_4.mapper.EmailForLogsMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@RequiredArgsConstructor
@Repository
public class EmailForLogsDAOImpl implements EmailForLogsDAO {
    private final EmailForLogsDao emailForLogsDao;
    private final EmailForLogsMapper emailForLogsMapper;

    @Override
    public void insert(EmailForLogsDTO logDTO) {
        emailForLogsDao.insert(emailForLogsMapper.toPojo(logDTO));
    }

    @Override
    public List<EmailForLogsDTO> getAll() {
        return emailForLogsDao.findAll().stream().map(emailForLogsMapper::toDTO).toList();
    }

    @Override
    public EmailForLogsDTO getById(Long id) {
        return emailForLogsMapper.toDTO(emailForLogsDao.findById(id));
    }

    @Override
    public void delete(Long id) {
        emailForLogsDao.deleteById(id);
    }

    @Override
    public void update(EmailForLogsDTO emailForLogsDTO) {
        emailForLogsDao.update(emailForLogsMapper.toPojo(emailForLogsDTO));
    }
}
