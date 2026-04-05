package com.insurance.insurancesystem.service;

import com.insurance.insurancesystem.entity.*;
import com.insurance.insurancesystem.repository.*;
import org.springframework.stereotype.Service;

@Service
public class ClaimService {

    private final ClaimRepository claimRepository;
    private final PurchaseRepository purchaseRepository;

    public ClaimService(ClaimRepository claimRepository,
                        PurchaseRepository purchaseRepository) {
        this.claimRepository = claimRepository;
        this.purchaseRepository = purchaseRepository;
    }

    public Claim submitClaim(Long purchaseId, String description, String docUrl) {
        Purchase purchase = purchaseRepository.findById(purchaseId).orElseThrow();

        Claim claim = new Claim();
        claim.setPurchase(purchase);
        claim.setDescription(description);
        claim.setDocumentUrl(docUrl);
        claim.setStatus("PENDING");

        return claimRepository.save(claim);
    }

    public Claim updateClaimStatus(Long claimId, String status) {
        Claim claim = claimRepository.findById(claimId).orElseThrow();
        claim.setStatus(status);
        return claimRepository.save(claim);
    }
}