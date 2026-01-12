package com.example.lab_4.dao;


import com.example.lab_4.dto.OrganizationDTO;

import java.util.List;

public interface OrganizationDAO {
    OrganizationDTO getById(Long id);
    List<OrganizationDTO> getAll();
}
