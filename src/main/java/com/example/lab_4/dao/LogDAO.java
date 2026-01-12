package com.example.lab_4.dao;

import com.example.lab_4.dto.LogDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface LogDAO {
    void insert(LogDTO logDTO);
    Page<LogDTO> getAll(Pageable pageable);
}
