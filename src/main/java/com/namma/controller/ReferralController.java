package com.namma.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.namma.dto.ReferralRequestDto;
import com.namma.entity.Referral;
import com.namma.service.ReferralService;

@RestController
@RequestMapping("/api/referrals")
public class ReferralController {

    private final ReferralService referralService;

    public ReferralController(ReferralService referralService) {
        this.referralService = referralService;
    }

    @PostMapping
    public ResponseEntity<Referral> createReferral(
            @RequestBody ReferralRequestDto request) {

        Referral referral = referralService.createReferral(request);

        return ResponseEntity.ok(referral);
    }
}