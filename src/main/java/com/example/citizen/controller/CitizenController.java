package com.example.citizen.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.citizen.dto.VaccinationCenter;
import com.example.citizen.entity.Citizen;
import com.example.citizen.proxy.VaccinationProxy;
import com.example.citizen.service.CitizenServiceImpl;

@RestController
@RequestMapping("/citizens")
public class CitizenController {

    private final CitizenServiceImpl citizenService;
    private final VaccinationProxy openfiegnProxy;

    public CitizenController(CitizenServiceImpl citizenService, VaccinationProxy openfiegnProxy) {
        this.citizenService = citizenService;
        this.openfiegnProxy = openfiegnProxy;
    }


    @PostMapping("/save")
    @ResponseStatus(HttpStatus.CREATED)
    public Citizen createCitizen(@RequestBody Citizen citizen) {
    	VaccinationCenter vc = openfiegnProxy.getVaccinationCenter(citizen.getVaccinationId());
    	if (vc == null) {
    		throw new RuntimeException("VaccinationCenter is Not Found With ID "+citizen.getCitizenId());
    	}else {
        return citizenService.createCitizen(citizen);
    	}
    }

    @GetMapping("/{citizenId}")
    @ResponseStatus(HttpStatus.OK)
    public Citizen getCitizenById(@PathVariable int citizenId) throws IllegalAccessException {
        return citizenService.getCitizenById(citizenId);
    }

    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public List<Citizen> getAllCitizens() {
        return citizenService.getAllCitizens();
    }

    @GetMapping("/vaccination/{vaccinationId}")
    @ResponseStatus(HttpStatus.OK)
    public List<Citizen> getCitizensByVaccinationId(@PathVariable int vaccinationId) {
        return citizenService.getCitizensByVaccinationId(vaccinationId);
    }

    @PutMapping("/{citizenId}")
    @ResponseStatus(HttpStatus.OK)
    public Citizen updateCitizenById(@PathVariable int citizenId, @RequestBody Citizen citizen) throws IllegalAccessException {
        return citizenService.updateCitizenById(citizenId, citizen);
    }

    @DeleteMapping("/{citizenId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCitizenById(@PathVariable int citizenId) {
        citizenService.deleteCitizenById(citizenId);
    }

}