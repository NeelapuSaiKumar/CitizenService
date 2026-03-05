package com.example.citizen.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VaccinationCenter {
	private int vaccinationCenterId;
	private String VaccinationCenterName;
}