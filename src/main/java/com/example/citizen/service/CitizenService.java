package com.example.citizen.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.citizen.entity.Citizen;

@Service
public interface CitizenService {

	public Citizen createCitizen(Citizen c);
	
	public Citizen getCitizenById(int citizenId) throws IllegalAccessException;
	
	public List<Citizen> getAllCitizens();
	
	public List<Citizen> getCitizensByVaccinationId(int vaccinationId);
	
	public Citizen updateCitizenById(int citizenId,Citizen c) throws IllegalAccessException;
	
	public void deleteCitizenById(int citizenId);
}
