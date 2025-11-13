package com.niga.aone.empbaselocal.controller;

import com.niga.aone.empbaselocal.dto.EmployeeDto;
import com.niga.aone.empbaselocal.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

  /*  private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }*/

    // ✅ Get all employees
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
        List<EmployeeDto> result = employeeService.getAllEmployees();
        return result.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
    }

    // ✅ Add a new employee
    @PostMapping
    public ResponseEntity<String> addEmployee(@RequestBody EmployeeDto employee) {
        employeeService.addEmployee(employee);
        return ResponseEntity.ok("Employee added successfully!");
    }

    // ✅ Get employees by department
    @GetMapping("/department/{department}")
    public ResponseEntity<List<EmployeeDto>> getEmployeesByDepartment(@PathVariable String department) {
        List<EmployeeDto> result = employeeService.getEmployeesByDepartment(department);
        return result.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
    }

    // ✅ Get employees with salary >= minSalary
    @GetMapping("/min-salary-than/{minSalary}")
    public ResponseEntity<List<EmployeeDto>> getEmployeesByMinSalary(@PathVariable double minSalary) {
        List<EmployeeDto> result = employeeService.getEmployeesByMinSalary(minSalary);
        return result.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
    }

    // ✅ Get employees with salary <= maxSalary
    @GetMapping("/max-salary-than/{maxSalary}")
    public ResponseEntity<List<EmployeeDto>> getEmployeesByMaxSalary(@PathVariable double maxSalary) {
        List<EmployeeDto> result = employeeService.getEmployeesByMaxSalary(maxSalary);
        return result.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
    }

    // ✅ Employee with Minimum Salary (single)
    @GetMapping("/min-salary-only")
    public ResponseEntity<EmployeeDto> getEmployeeWithMinSalaryOnly() {
        Optional<EmployeeDto> result = employeeService.getEmployeeWithMinSalaryOnly();
        return result.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ Employee with Maximum Salary (single)
    @GetMapping("/max-salary-only")
    public ResponseEntity<EmployeeDto> getEmployeeWithMaxSalaryOnly() {
        Optional<EmployeeDto> result = employeeService.getEmployeeWithMaxSalaryOnly();
        return result.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

//    // Get all employees
//    @GetMapping
//    public List<EmployeeDto> getAllEmployees() {
//        return employeeService.getAllEmployees();
//    }
//
//    // Add a new employee
//    @PostMapping
//    public String addEmployee(@RequestBody EmployeeDto employee) {
//        employeeService.addEmployee(employee);
//        return "Employee added successfully!";
//    }
//
//    // ✅ Get employees by department
//    @GetMapping("/department/{department}")
//    public List<EmployeeDto> getEmployeesByDepartment(@PathVariable String department) {
//        return employeeService.getEmployeesByDepartment(department);
//    }
//
//    // ✅ Get employees with salary >= minSalary
//    @GetMapping("/min-salary-than/{minSalary}")
//    public List<EmployeeDto> getEmployeesByMinSalary(@PathVariable double minSalary) {
//        return employeeService.getEmployeesByMinSalary(minSalary);
//    }
//
//    // ✅ Get employees with salary >= minSalary
//    @GetMapping("/max-salary-than/{maxSalary}")
//    public List<EmployeeDto> getEmployeesByMaxSalary(@PathVariable double maxSalary) {
//        return employeeService.getEmployeesByMaxSalary(maxSalary);
//    }
//
//    // ✅ Employee with Minimum Salary
//    @GetMapping("/min-salary-only")
//    public Optional<EmployeeDto> getEmployeeWithMinSalaryOnly() {
//        return employeeService.getEmployeeWithMinSalaryOnly();
//    }
//
//    // ✅ Employee with Maximum Salary
//    @GetMapping("/max-salary-only")
//    public Optional<EmployeeDto> getEmployeeWithMaxSalaryOnly() {
//        return employeeService.getEmployeeWithMaxSalaryOnly();
//    }


    // ✅ Employees with Minimum Salary
    @GetMapping("/min-salary")
    public ResponseEntity<List<EmployeeDto>> getEmployeesWithMinSalary() {
        List<EmployeeDto> result = employeeService.getEmployeesWithMinSalary();
        return result.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
    }

    // ✅ Employees with Maximum Salary
    @GetMapping("/max-salary")
    public ResponseEntity<List<EmployeeDto>> getEmployeesWithMaxSalary() {
        List<EmployeeDto> result = employeeService.getEmployeesWithMaxSalary();
        return result.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
    }

    // Top N highest paid employees
    @GetMapping("/top-n/{n}")
    public ResponseEntity<List<EmployeeDto>> getTopNHighestPaidEmployees(@PathVariable int n) {
        List<EmployeeDto> result = employeeService.getTopNHighestPaidEmployees(n);
        return result.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
    }

    // Bottom N lowest paid employees
    @GetMapping("/bottom-n/{n}")
    public ResponseEntity<List<EmployeeDto>> getBottomNLowestPaidEmployees(@PathVariable int n) {
        List<EmployeeDto> result = employeeService.getBottomNLowestPaidEmployees(n);
        return result.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
    }

}
