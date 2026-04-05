package com.insurance.insurancesystem.repository;

import com.insurance.insurancesystem.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
}