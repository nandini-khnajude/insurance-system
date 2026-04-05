package com.insurance.insurancesystem.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
public class Purchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Policy policy;

    private String status;
}