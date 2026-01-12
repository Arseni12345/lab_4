package com.example.lab_4.dao;

import com.example.lab_4.dto.EmployeeDTO;

import java.util.List;
import java.util.Optional;

public interface EmployeeDAO {
    List<EmployeeDTO> getAll();
    EmployeeDTO create(EmployeeDTO employee);
    EmployeeDTO update(EmployeeDTO employee);
    void deleteEmployee(Long id);
    Optional<EmployeeDTO> getById(Long id);
}
