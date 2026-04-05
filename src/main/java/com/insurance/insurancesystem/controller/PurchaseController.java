package com.insurance.insurancesystem.controller;

import com.insurance.insurancesystem.entity.Purchase;
import com.insurance.insurancesystem.service.PurchaseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/purchase")
public class PurchaseController {

    private final PurchaseService purchaseService;

    public PurchaseController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @PostMapping("/{userId}/{policyId}")
    public Purchase purchasePolicy(@PathVariable Long userId,
                                   @PathVariable Long policyId) {
        return purchaseService.purchasePolicy(userId, policyId);
    }
}