package com.insurance.insurancesystem.service;

import com.insurance.insurancesystem.entity.*;
import com.insurance.insurancesystem.repository.*;
import org.springframework.stereotype.Service;

@Service
public class PurchaseService {

    private final PurchaseRepository purchaseRepository;
    private final UserRepository userRepository;
    private final PolicyRepository policyRepository;

    public PurchaseService(PurchaseRepository purchaseRepository,
                           UserRepository userRepository,
                           PolicyRepository policyRepository) {
        this.purchaseRepository = purchaseRepository;
        this.userRepository = userRepository;
        this.policyRepository = policyRepository;
    }

    public Purchase purchasePolicy(Long userId, Long policyId) {
        User user = userRepository.findById(userId).orElseThrow();
        Policy policy = policyRepository.findById(policyId).orElseThrow();

        Purchase purchase = new Purchase();
        purchase.setUser(user);
        purchase.setPolicy(policy);
        purchase.setStatus("ACTIVE");

        return purchaseRepository.save(purchase);
    }
}