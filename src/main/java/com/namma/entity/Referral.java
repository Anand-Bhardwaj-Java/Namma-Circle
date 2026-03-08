package com.namma.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "referrals",uniqueConstraints = @UniqueConstraint(columnNames = {"candidate_id","company_id"}))
public class Referral {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "referrer_id")
	private Long referrerId;
	@Column(name="candidate_id")
	private Long candidateId;
	@Column(name = "company_id")
	private Long companyId;
}
