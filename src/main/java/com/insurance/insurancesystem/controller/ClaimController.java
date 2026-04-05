package com.insurance.insurancesystem.controller;

import com.insurance.insurancesystem.entity.Claim;
import com.insurance.insurancesystem.service.ClaimService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/claims")
public class ClaimController {

    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    @PostMapping("/{purchaseId}")
    public Claim submitClaim(@PathVariable Long purchaseId,
                             @RequestParam String description,
                             @RequestParam String docUrl) {
        return claimService.submitClaim(purchaseId, description, docUrl);
    }

    @PutMapping("/{claimId}")
    public Claim updateStatus(@PathVariable Long claimId,
                              @RequestParam String status) {
        return claimService.updateClaimStatus(claimId, status);
    }
}