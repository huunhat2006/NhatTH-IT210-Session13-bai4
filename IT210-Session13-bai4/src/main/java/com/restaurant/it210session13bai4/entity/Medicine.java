package com.restaurant.it210session13bai4.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "medicines")
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "medicine_code", nullable = false, unique = true)
    private String code;

    @Column(name = "medicine_name", nullable = false)
    private String name;

    @Column(name = "unit")
    private String unit;

    @Column(name = "expiry_date", nullable = false)
    private LocalDate expiryDate;

    public Medicine() {
    }

    public Medicine(String code, String name, String unit, LocalDate expiryDate) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.expiryDate = expiryDate;
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }
}