package com.example.lab_4.dao.impl;

import com.example.jooq.tables.daos.OrganizationDao;
import com.example.lab_4.dao.OrganizationDAO;
import com.example.lab_4.dto.OrganizationDTO;
import com.example.lab_4.mapper.OrganizationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class OrganizationDAOImpl implements OrganizationDAO {
    private final OrganizationDao superDao;
    private final OrganizationMapper mapper;

    @Override
    public OrganizationDTO getById(Long id) {
        return mapper.toDTO(superDao.findById(id));
    }

    @Override
    public List<OrganizationDTO> getAll() {
        return superDao.findAll().stream().map(mapper::toDTO).toList();
    }
}
