package com.niga.aone.empbaselocal.services;

import com.niga.aone.empbaselocal.dto.EmployeeDto;
import com.niga.aone.empbaselocal.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

   /* private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }*/

    public List<EmployeeDto> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public void addEmployee(EmployeeDto employee) {
        employeeRepository.addEmployee(employee);
    }

    // ✅ Find employees by department
    public List<EmployeeDto> getEmployeesByDepartment(String department) {
        return employeeRepository.findAll().stream()
                .filter(emp -> emp.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    // ✅ Find employees with salary >= minSalary
    public List<EmployeeDto> getEmployeesByMaxSalary(double minSalary) {
        return employeeRepository.findAll().stream()
                .filter(emp -> emp.getSalary() >= minSalary)
                .collect(Collectors.toList());
    }
    // ✅ Find employees with salary >= minSalary
    public List<EmployeeDto> getEmployeesByMinSalary(double minSalary) {
        return employeeRepository.findAll().stream()
                .filter(emp -> emp.getSalary() <= minSalary)
                .collect(Collectors.toList());
    }

    // ✅ Get employee with minimum salary
    public Optional<EmployeeDto> getEmployeeWithMinSalaryOnly() {
        return employeeRepository.findAll().stream()
                .min(Comparator.comparingDouble(EmployeeDto::getSalary));
    }

    // ✅ Get employee with maximum salary
    public Optional<EmployeeDto> getEmployeeWithMaxSalaryOnly() {
        return employeeRepository.findAll().stream()
                .max(Comparator.comparingDouble(EmployeeDto::getSalary));
    }


    // ✅ Employees with minimum salary
    public List<EmployeeDto> getEmployeesWithMinSalary() {
        List<EmployeeDto> employees = employeeRepository.findAll();
        if (employees.isEmpty()) return List.of();

        double minSalary = employees.stream()
                .min(Comparator.comparingDouble(EmployeeDto::getSalary))
                .get()
                .getSalary();

        return employees.stream()
                .filter(emp -> emp.getSalary() == minSalary)
                .toList();
    }

    // ✅ Employees with maximum salary
    public List<EmployeeDto> getEmployeesWithMaxSalary() {
        List<EmployeeDto> employees = employeeRepository.findAll();
        if (employees.isEmpty()) return List.of();

        double maxSalary = employees.stream()
                .max(Comparator.comparingDouble(EmployeeDto::getSalary))
                .get()
                .getSalary();

        return employees.stream()
                .filter(emp -> emp.getSalary() == maxSalary)
                .toList();
    }

    public List<EmployeeDto> getTopNHighestPaidEmployees(int n) {
        if (n <= 0) return List.of();

        return employeeRepository.findAll().stream()
                .sorted(Comparator.comparingDouble(EmployeeDto::getSalary).reversed())
                .limit(n)
                .toList();
    }

    // Bottom N lowest paid employees
    public List<EmployeeDto> getBottomNLowestPaidEmployees(int n) {
        if (n <= 0) return List.of();

        return employeeRepository.findAll().stream()
                .sorted(Comparator.comparingDouble(EmployeeDto::getSalary)) // ascending order
                .limit(n)
                .toList();
    }

}
