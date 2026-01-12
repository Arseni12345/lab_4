package com.example.lab_4.dao.impl;

import com.example.jooq.tables.daos.EmployeeDao;
import com.example.jooq.tables.pojos.Employee;
import com.example.lab_4.dao.EmployeeDAO;
import com.example.lab_4.dao.OrganizationDAO;
import com.example.lab_4.dto.EmployeeDTO;
import com.example.lab_4.dto.OrganizationDTO;
import com.example.lab_4.mapper.EmployeeMapper;
import lombok.RequiredArgsConstructor;
import org.jooq.DSLContext;
import org.jooq.Record;
import org.jooq.RecordMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import static com.example.jooq.tables.Employee.EMPLOYEE;
import static com.example.jooq.tables.Organization.ORGANIZATION;


@RequiredArgsConstructor
@Repository
public class EmployeeDAOImpl implements EmployeeDAO {
    private final EmployeeDao superDao;
    private final DSLContext context;
    private final EmployeeMapper mapper;
    private final OrganizationDAO organizationDAO;

    @Override
    public List<EmployeeDTO> getAll() {
        return context.select(EMPLOYEE.ID.as("e.id"),
                        EMPLOYEE.NAME.as("e.name"),
                        ORGANIZATION.ID.as("o.id"),
                        ORGANIZATION.NAME.as("o.name"),
                        ORGANIZATION.CODE.as("o.code")
                )
                .from(EMPLOYEE)
                .leftJoin(ORGANIZATION)
                    .on(EMPLOYEE.ORGANIZATION_ID.eq(ORGANIZATION.ID))
                .fetch((RecordMapper<Record, EmployeeDTO>) r -> EmployeeDTO.builder()
                        .id(r.get("e.id", Long.class))
                        .name(r.get("e.name", String.class))
                        .organizationDTO(OrganizationDTO.builder()
                                .id(r.get("o.id", Long.class))
                                .name(r.get("o.name", String.class))
                                .code(r.get("o.code", String.class))
                                .build())
                        .build());
    }

    @Override
    public EmployeeDTO create(EmployeeDTO employee) {
        return context.insertInto(EMPLOYEE,
                EMPLOYEE.NAME,
                EMPLOYEE.ORGANIZATION_ID
        ).values(employee.getName(),
                employee.getOrganizationDTO().getId())
                .returning()
                .fetchOneInto(EmployeeDTO.class);
    }

    @Override
    public EmployeeDTO update(EmployeeDTO employee) {
        return context.update(EMPLOYEE)
                .set(EMPLOYEE.NAME, employee.getName())
                .set(EMPLOYEE.ORGANIZATION_ID, employee.getOrganizationDTO().getId())
                .where(EMPLOYEE.ID.eq(employee.getId()))
                .returning()
                .fetchOneInto(EmployeeDTO.class);
    }

    @Override
    public void deleteEmployee(Long id) {
        superDao.deleteById(id);
    }

    @Override
    public Optional<EmployeeDTO> getById(Long id) {
        Employee employee = superDao.findById(id);
        if (employee == null) {
            return Optional.empty();
        }
        EmployeeDTO employeeDTO = mapper.toDTO(employee);
        employeeDTO.setOrganizationDTO(organizationDAO.getById(employee.getOrganizationId()));

        return Optional.of(employeeDTO);
    }
}
