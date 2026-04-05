package com.insurance.insurancesystem.service;

import com.insurance.insurancesystem.entity.Policy;
import com.insurance.insurancesystem.repository.PolicyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PolicyService {

    private final PolicyRepository policyRepository;

    public PolicyService(PolicyRepository policyRepository) {
        this.policyRepository = policyRepository;
    }

    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }

    public Policy addPolicy(Policy policy) {
        return policyRepository.save(policy);
    }
}