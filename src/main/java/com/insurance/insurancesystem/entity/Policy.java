
package com.insurance.insurancesystem.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String policyName;
    private String description;
    private double premium;
}