package com.example.citizen.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.citizen.dto.VaccinationCenter;

@Component
@FeignClient(name = "VACCINATIONSERVICE", url = "http://localhost:8093")
public interface VaccinationProxy {
	@GetMapping("/vaccination/get/{vaccinationId}")
	public VaccinationCenter getVaccinationCenter(@PathVariable int vaccinationId);
}
