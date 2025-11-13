package com.niga.aone.empbaselocal.repository;

import com.niga.aone.empbaselocal.dto.EmployeeDto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepository {

    private final List<EmployeeDto> employees = new ArrayList<>();

    public EmployeeRepository() {
        employees.add(new EmployeeDto("John Doe", "IT", 60000));
        employees.add(new EmployeeDto("Jane Smith", "HR", 55000));
        employees.add(new EmployeeDto("Michael Johnson", "Finance", 70000));
        employees.add(new EmployeeDto("Emily Davis", "IT", 62000));
        employees.add(new EmployeeDto("David Brown", "Marketing", 50000));
        employees.add(new EmployeeDto("Sophia Wilson", "Sales", 58000));
        employees.add(new EmployeeDto("Daniel Miller", "Finance", 75000));
        employees.add(new EmployeeDto("Olivia Taylor", "HR", 54000));
        employees.add(new EmployeeDto("James Anderson", "IT", 68000));
        employees.add(new EmployeeDto("Emma Thomas", "Marketing", 51000));
    }

    public List<EmployeeDto> findAll() {
        return employees;
    }

    public void addEmployee(EmployeeDto employee) {
        employees.add(employee);
    }
}
