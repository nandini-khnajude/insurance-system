package com.insurance.insurancesystem.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Purchase purchase;

    private String description;
    private String documentUrl;

    private String status;
}