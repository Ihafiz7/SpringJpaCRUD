package com.abc.CRUD.service;


import com.abc.CRUD.entity.Employee;
import com.abc.CRUD.enums.Gender;
import com.abc.CRUD.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EmployeeService {

    private final EmployeeRepo repository;

    public EmployeeService(EmployeeRepo repository) {
        this.repository = repository;
    }


    // ===============================
    // 🔹 CRUD Methods
    // ===============================

    public Employee save(Employee employee) {
        return repository.save(employee);
    }

    public List<Employee> findAll() {
        return repository.findAll();
    }

    public Optional<Employee> findById(Long id) {
        return repository.findById(id);
    }

    public Employee update(Long id, Employee updatedEmployee) {
        return repository.findById(id).map(employee -> {
            employee.setName(updatedEmployee.getName());
            employee.setAge(updatedEmployee.getAge());
            employee.setSalary(updatedEmployee.getSalary());
            employee.setBonus(updatedEmployee.getBonus());
            employee.setActive(updatedEmployee.isActive());
            employee.setHireDate(updatedEmployee.getHireDate());
            employee.setGender(updatedEmployee.getGender());
            employee.setEmployeeCode(updatedEmployee.getEmployeeCode());
            employee.setAddress(updatedEmployee.getAddress());
            employee.setCreatedAt(updatedEmployee.getCreatedAt());
            return repository.save(employee);
        }).orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    // ===============================
    // 🔹 Derived Query Methods
    // ===============================

    public List<Employee> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    public List<Employee> searchByActive(boolean active) {
        return repository.findByActive(active);
    }

    public List<Employee> searchBySalary(double salary) {
        return repository.findBySalaryGreaterThan(salary);
    }

    public List<Employee> searchByBonusRange(float min, float max) {
        return repository.findByBonusBetween(min, max);
    }

    public List<Employee> searchByGender(Gender gender) {
        return repository.findByGender(gender);
    }

    public List<Employee> searchByHireDateAfter(Date date) {
        return repository.findByHireDateAfter(date);
    }

//    public List<Employee> searchByBalance(BigDecimal balance) {
//        return repository.findByBalanceGreaterThan(balance);
//    }

    public Employee searchByEmployeeCode(UUID code) {
        return repository.findByEmployeeCode(code);
    }

    // ===============================
    // 🔹 JPQL Query Methods
    // ===============================

    public List<Employee> findEmployeesByGender(Gender gender) {
        return repository.findEmployeesByGender(gender);
    }

    public List<Employee> findEmployeesWithSalaryGreaterThan(double salary) {
        return repository.findEmployeesWithSalaryGreaterThan(salary);
    }

    public List<Employee> searchByNamePattern(String name) {
        return repository.searchByNamePattern(name);
    }

    public long countEmployeesByActive(boolean active) {
        return repository.countEmployeesByActive(active);
    }

    // ===============================
    // 🔹 Native Query Methods
    // ===============================

    public List<Employee> findEmployeesByMinAge(int age) {
        return repository.findEmployeesByMinAge(age);
    }

    public List<Employee> searchByAddress(String keyword) {
        return repository.searchByAddress(keyword);
    }

    public List<Employee> findTopSalaries(int limit) {
        return repository.findTopSalaries(limit);
    }

    public long countEmployeesHiredAfter(String date) {
        return repository.countEmployeesHiredAfter(date);
    }

    // =============================
    // 🔹 Date/Time Queries
    // =============================

    public List<Employee> findByHireDateAfter(LocalDate date) {
        return repository.findByHireDateAfter(date);
    }

    public List<Employee> findByBirthDateBefore(Date date) {
        return repository.findByBirthDateBefore(date);
    }

    public List<Employee> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end) {
        return repository.findByCreatedAtBetween(start, end);
    }

    public List<Employee> findEmployeesHiredBetween(LocalDate start, LocalDate end) {
        return repository.findEmployeesHiredBetween(start, end);
    }

    public List<Employee> findEmployeesCreatedAfter(LocalDateTime dateTime) {
        return repository.findEmployeesCreatedAfter(dateTime);
    }

    public List<Employee> findEmployeesBornBefore(Date date) {
        return repository.findEmployeesBornBefore(date);
    }

    public List<Employee> findEmployeesCreatedBetween(LocalDateTime start, LocalDateTime end) {
        return repository.findEmployeesCreatedBetween(start, end);
    }
}
