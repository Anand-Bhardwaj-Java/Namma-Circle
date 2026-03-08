package com.namma.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.namma.entity.Referral;

public interface ReferralRepository extends JpaRepository<Referral, Long>{

	boolean existsByCandidateIdAndCompanyId(long candidateId, long companyId);
	
}
