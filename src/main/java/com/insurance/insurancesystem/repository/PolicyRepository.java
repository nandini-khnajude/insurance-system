package com.insurance.insurancesystem.repository;

import com.insurance.insurancesystem.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyRepository extends JpaRepository<Policy, Long> {
}