package com.abc.CRUD.entity;

import com.abc.CRUD.enums.Gender;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // Primary Key (Long)

    private String name;  // String
    private int age;  // int
    private double salary;  // double
    private float bonus;  // float
    private boolean active;  // boolean
    private char grade;  // char

    private short employeeRank;
    private byte level;  // byte
    private long experience;  // long

    private BigDecimal accountBalance; // BigDecimal (for money values)

    @Temporal(TemporalType.DATE)
    private Date hireDate;  // java.util.Date

    private LocalDate birthDate;  // Java 8 Date/Time
    private LocalDateTime createdAt;  // Java 8 Date/Time

    @Enumerated(EnumType.STRING)
    private Gender gender; // Enum

    @Lob
    private String address; // Large text

    @Lob
    private byte[] profilePicture; // Binary data (images, files)

    @Column(unique = true, nullable = false)
    private UUID employeeCode; // UUID
}
