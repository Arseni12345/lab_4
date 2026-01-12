package com.example.lab_4.service.impl;

import com.example.lab_4.dao.OrganizationDAO;
import com.example.lab_4.dto.OrganizationDTO;
import com.example.lab_4.service.OrganizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {
    private final OrganizationDAO organizationDAO;

    @Override
    public List<OrganizationDTO> getAll() {
        return organizationDAO.getAll();
    }
}
