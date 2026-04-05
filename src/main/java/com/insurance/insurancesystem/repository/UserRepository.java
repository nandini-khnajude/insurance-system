package com.insurance.insurancesystem.repository;

import com.insurance.insurancesystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}