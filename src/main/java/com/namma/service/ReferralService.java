package com.namma.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.namma.dto.ReferralRequestDto;
import com.namma.entity.Referral;
import com.namma.repository.ReferralRepository;

@Service
public class ReferralService {

    private final ReferralRepository referralRepository;

    public ReferralService(ReferralRepository referralRepository) {
        this.referralRepository = referralRepository;
    }

    @Transactional
    public Referral createReferral(ReferralRequestDto request) {

        boolean alreadyExists = referralRepository
                .existsByCandidateIdAndCompanyId(
                        request.getCandidateId(),
                        request.getCompanyId());

        if (alreadyExists) {
            throw new RuntimeException("Candidate already referred to this company");
        }

        Referral referral = new Referral();

        referral.setReferrerId(request.getReferrerId());
        referral.setCandidateId(request.getCandidateId());
        referral.setCompanyId(request.getCompanyId());

        return referralRepository.save(referral);
    }
}