package com.insurance.insurancesystem.repository;

import com.insurance.insurancesystem.entity.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
}