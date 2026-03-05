package com.example.citizen.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.example.citizen.entity.Citizen;
import com.example.citizen.repository.CitizenRepository;

@Service
public class CitizenServiceImpl implements CitizenService{
	
	private final CitizenRepository citizenRepo;

	public CitizenServiceImpl(CitizenRepository citizenRepo) {
		super();
		this.citizenRepo = citizenRepo;
	}

	@ResponseStatus(value = HttpStatus.CREATED)
	@Override
	public Citizen createCitizen(Citizen c) {
		Citizen c1 = citizenRepo.save(c);
		return c1;
	}

	@ResponseStatus(value=HttpStatus.OK)
	@Override
	public Citizen getCitizenById(int citizenId) throws IllegalAccessException {
		Citizen c2 = citizenRepo.findById(citizenId).orElseThrow(()->new IllegalAccessException("Citizen is not Found with ID "+citizenId));
		return c2;
	}

	@ResponseStatus(value=HttpStatus.OK)
	@Override
	public List<Citizen> getAllCitizens() {
		List<Citizen> c3 = citizenRepo.findAll();
		return c3;
	}

	@ResponseStatus(value=HttpStatus.OK)
	@Override
	public List<Citizen> getCitizensByVaccinationId(int vaccinationId) {
		List<Citizen> c4 = citizenRepo.findCitizenNamesByVaccinationId(vaccinationId);
		return c4;
	}

	@ResponseStatus(value = HttpStatus.CREATED)
	@Override
	public Citizen updateCitizenById(int citizenId,Citizen c) throws IllegalAccessException {
		Citizen c5 = citizenRepo.findById(citizenId).orElseThrow(()->new IllegalAccessException("Citizen is not Found with ID "+citizenId));
			c5.setCitizenName(c.getCitizenName());
			c5.setVaccinationId(c.getVaccinationId());
			return citizenRepo.save(c5);
	}

	@ResponseStatus(value=HttpStatus.NO_CONTENT)
	@Override
	public void deleteCitizenById(int citizenId) {
		 if (!citizenRepo.existsById(citizenId)) {
		        throw new RuntimeException("Citizen not found with ID " + citizenId);
		    }else {
		    citizenRepo.deleteById(citizenId);
		    }
	}

}
