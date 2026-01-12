package com.example.lab_4.service.impl;

import com.example.lab_4.dao.EmployeeDAO;
import com.example.lab_4.dto.EmployeeDTO;
import com.example.lab_4.logger.LoggerAudit;
import com.example.lab_4.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.example.jooq.tables.Employee.EMPLOYEE;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeDAO employeeDao;
    private final LoggerAudit loggerAudit;

    @Override
    public List<EmployeeDTO> getAll() {
        return employeeDao.getAll();
    }

    @Override
    public EmployeeDTO getById(Long id) {
        return employeeDao.getById(id).orElseThrow(IllegalArgumentException::new);
    }

    @Override
    public void create(EmployeeDTO employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee can't be null");
        }
        if (employee.getOrganizationDTO() == null) {
            throw new IllegalArgumentException("OrganizationId can't be null");
        }
        EmployeeDTO employeeDTO = employeeDao.create(employee);
        employeeDTO.setOrganizationDTO(employee.getOrganizationDTO());
        loggerAudit.create(EMPLOYEE.getName(), employeeDTO);
    }

    @Override
    public void update(EmployeeDTO employee) {
        if (employee.getId() == null) {
            throw new IllegalArgumentException("Id can't be null with update");
        }
        Optional<EmployeeDTO> oldEmployeeOpt = employeeDao.getById(employee.getId());
        if (oldEmployeeOpt.isEmpty()) {
            throw new IllegalArgumentException("Can't find employee with id = %d".formatted(employee.getId()));
        }
        EmployeeDTO oldEmployee = oldEmployeeOpt.get();
        oldEmployee.getOrganizationDTO().setCode(null);
        oldEmployee.getOrganizationDTO().setName(null);
        EmployeeDTO newEmployee = employeeDao.update(employee);
        newEmployee.setOrganizationDTO(employee.getOrganizationDTO());
        loggerAudit.update(EMPLOYEE.getName(), oldEmployee, newEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeDao.deleteEmployee(id);
        loggerAudit.delete(EMPLOYEE.getName(), id);
    }
}
