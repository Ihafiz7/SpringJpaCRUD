package com.abc.CRUD.repository;

import com.abc.CRUD.entity.Employee;
import com.abc.CRUD.enums.Gender;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Long> {
    // Search by name (case insensitive contains)
    List<Employee> findByNameContainingIgnoreCase(String name);

    // Search by active status
    List<Employee> findByActive(boolean active);

    // Search by salary greater than
    List<Employee> findBySalaryGreaterThan(double salary);

    // Search by bonus between
    List<Employee> findByBonusBetween(float min, float max);

    // Search by gender
    List<Employee> findByGender(Gender gender);

    // Search by hireDate after
    List<Employee> findByHireDateAfter(java.util.Date date);

    // Search by account balance greater than
    List<Employee> findByAccountBalanceGreaterThan(BigDecimal balance);

    // Search by employeeCode (UUID)
    Employee findByEmployeeCode(UUID employeeCode);

    // JPQL: Find employees by gender
    @Query("SELECT e FROM Employee e WHERE e.gender = :gender")
    List<Employee> findEmployeesByGender(@Param("gender") Gender gender);

    // JPQL: Find employees with salary above a threshold
    @Query("SELECT e FROM Employee e WHERE e.salary > :salary")
    List<Employee> findEmployeesWithSalaryGreaterThan(@Param("salary") double salary);

    // JPQL: Find employees by name pattern
    @Query("SELECT e FROM Employee e WHERE LOWER(e.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Employee> searchByNamePattern(@Param("name") String name);

    // JPQL: Count employees by active status
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.active = :active")
    long countEmployeesByActive(@Param("active") boolean active);


    //    ----
   // Native SQL: Find employees by minimum age
    @Query(value = "SELECT * FROM employee e WHERE e.age >= :age", nativeQuery = true)
    List<Employee> findEmployeesByMinAge(@Param("age") int age);

    // Native SQL: Search employees by address keyword
    @Query(value = "SELECT * FROM employee e WHERE e.address LIKE %:keyword%", nativeQuery = true)
    List<Employee> searchByAddress(@Param("keyword") String keyword);

    // Native SQL: Find top N highest salaries
    @Query(value = "SELECT * FROM employee e ORDER BY e.salary DESC LIMIT :limit", nativeQuery = true)
    List<Employee> findTopSalaries(@Param("limit") int limit);

    // Native SQL: Count employees hired after a given date
    @Query(value = "SELECT COUNT(*) FROM employee e WHERE e.hire_date > :date", nativeQuery = true)
    long countEmployeesHiredAfter(@Param("date") String date);

        // =============================
        // 🔹 Derived Queries
        // =============================

        // LocalDate → hireDate after
        List<Employee> findByHireDateAfter(LocalDate date);

        // Date → birthDate before
        List<Employee> findByBirthDateBefore(Date date);

        // LocalDateTime → createdAt between
        List<Employee> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

        // =============================
        // 🔹 JPQL Queries
        // =============================

        @Query("SELECT e FROM Employee e WHERE e.hireDate BETWEEN :start AND :end")
        List<Employee> findEmployeesHiredBetween(LocalDate start, LocalDate end);

        @Query("SELECT e FROM Employee e WHERE e.createdAt > :dateTime")
        List<Employee> findEmployeesCreatedAfter(LocalDateTime dateTime);

        // =============================
        // 🔹 Native SQL Queries
        // =============================

        @Query(value = "SELECT * FROM employee e WHERE e.birth_date < :date", nativeQuery = true)
        List<Employee> findEmployeesBornBefore(Date date);

        @Query(value = "SELECT * FROM employee e WHERE e.created_at BETWEEN :start AND :end", nativeQuery = true)
        List<Employee> findEmployeesCreatedBetween(LocalDateTime start, LocalDateTime end);
}