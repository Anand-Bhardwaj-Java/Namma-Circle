package com.namma.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReferralRequestDto {
	private long referrerId;
	private long candidateId;
	private long companyId;
}
