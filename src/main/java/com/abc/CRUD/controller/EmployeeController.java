package com.abc.CRUD.controller;


import com.abc.CRUD.entity.Employee;
import com.abc.CRUD.enums.Gender;
import com.abc.CRUD.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }
    @PostMapping
    public Employee create(@RequestBody Employee employee) {
        return service.save(employee);
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return service.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee employee) {
        return service.update(id, employee);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Employee deleted successfully!";
    }

    // ===============================
    // 🔹 Derived Query Search APIs
    // ===============================

    @GetMapping("/search/name")
    public List<Employee> searchByName(@RequestParam String name) {
        return service.searchByName(name);
    }

    @GetMapping("/search/active")
    public List<Employee> searchByActive(@RequestParam boolean active) {
        return service.searchByActive(active);
    }

    @GetMapping("/search/salary")
    public List<Employee> searchBySalary(@RequestParam double salary) {
        return service.searchBySalary(salary);
    }

    @GetMapping("/search/bonus")
    public List<Employee> searchByBonusRange(@RequestParam float min, @RequestParam float max) {
        return service.searchByBonusRange(min, max);
    }

    @GetMapping("/search/gender")
    public List<Employee> searchByGender(@RequestParam Gender gender) {
        return service.searchByGender(gender);
    }

    @GetMapping("/search/hireDate")
    public List<Employee> searchByHireDateAfter(@RequestParam Date date) {
        return service.searchByHireDateAfter(date);
    }

//    @GetMapping("/search/balance")
//    public List<Employee> searchByBalance(@RequestParam BigDecimal balance) {
//        return service.searchByBalance(balance);
//    }

    @GetMapping("/search/code/{code}")
    public Employee searchByEmployeeCode(@PathVariable UUID code) {
        return service.searchByEmployeeCode(code);
    }

    // ===============================
    // 🔹 JPQL Query APIs
    // ===============================

    @GetMapping("/jpql/gender")
    public List<Employee> findByGenderJPQL(@RequestParam Gender gender) {
        return service.findEmployeesByGender(gender);
    }

    @GetMapping("/jpql/salary")
    public List<Employee> findBySalaryJPQL(@RequestParam double salary) {
        return service.findEmployeesWithSalaryGreaterThan(salary);
    }

    @GetMapping("/jpql/name")
    public List<Employee> searchByNameJPQL(@RequestParam String name) {
        return service.searchByNamePattern(name);
    }

    @GetMapping("/jpql/count")
    public long countByActiveJPQL(@RequestParam boolean active) {
        return service.countEmployeesByActive(active);
    }

    // ===============================
    // 🔹 Native SQL Query APIs
    // ===============================

    @GetMapping("/native/age")
    public List<Employee> findByMinAgeNative(@RequestParam int age) {
        return service.findEmployeesByMinAge(age);
    }

    @GetMapping("/native/address")
    public List<Employee> searchByAddressNative(@RequestParam String keyword) {
        return service.searchByAddress(keyword);
    }

    @GetMapping("/native/top-salaries")
    public List<Employee> findTopSalariesNative(@RequestParam int limit) {
        return service.findTopSalaries(limit);
    }

    @GetMapping("/native/count-hired")
    public long countEmployeesHiredAfterNative(@RequestParam String date) {
        return service.countEmployeesHiredAfter(date);
    }

    @GetMapping("/search/hire-date-after")
    public List<Employee> findByHireDateAfter(@RequestParam LocalDate date) {
        return service.findByHireDateAfter(date);
    }

    @GetMapping("/search/birth-date-before")
    public List<Employee> findByBirthDateBefore(@RequestParam Date date) {
        return service.findByBirthDateBefore(date);
    }

    @GetMapping("/search/created-between")
    public List<Employee> findByCreatedAtBetween(@RequestParam LocalDateTime start,
                                                 @RequestParam LocalDateTime end) {
        return service.findByCreatedAtBetween(start, end);
    }

    @GetMapping("/search/hired-between")
    public List<Employee> findEmployeesHiredBetween(@RequestParam LocalDate start,
                                                    @RequestParam LocalDate end) {
        return service.findEmployeesHiredBetween(start, end);
    }

    @GetMapping("/search/created-after")
    public List<Employee> findEmployeesCreatedAfter(@RequestParam LocalDateTime dateTime) {
        return service.findEmployeesCreatedAfter(dateTime);
    }

    @GetMapping("/search/born-before")
    public List<Employee> findEmployeesBornBefore(@RequestParam Date date) {
        return service.findEmployeesBornBefore(date);
    }

    @GetMapping("/search/created-native-between")
    public List<Employee> findEmployeesCreatedBetween(@RequestParam LocalDateTime start,
                                                      @RequestParam LocalDateTime end) {
        return service.findEmployeesCreatedBetween(start, end);
    }
}
