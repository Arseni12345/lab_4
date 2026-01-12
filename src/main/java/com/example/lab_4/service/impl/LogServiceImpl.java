package com.example.lab_4.service.impl;

import com.example.lab_4.dao.LogDAO;
import com.example.lab_4.dto.LogDTO;
import com.example.lab_4.service.LogService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogServiceImpl implements LogService {
    private final LogDAO logDAO;

    @Override
    public Page<LogDTO> getAll(Pageable pageable) {
        return logDAO.getAll(pageable);
    }
}
