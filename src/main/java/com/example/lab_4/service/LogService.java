package com.example.lab_4.service;

import com.example.lab_4.dto.LogDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface LogService {
    Page<LogDTO> getAll(Pageable pageable);
}
