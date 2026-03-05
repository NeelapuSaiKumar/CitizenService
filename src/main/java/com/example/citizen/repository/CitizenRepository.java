package com.example.citizen.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.citizen.entity.Citizen;

@Repository
public interface CitizenRepository extends JpaRepository<Citizen, Integer> {
	
	@Query("SELECT c FROM Citizen c WHERE c.vaccinationId = :vaccinationId")
	List<Citizen> findCitizenNamesByVaccinationId(@Param(value = "vaccinationId") int vaccinationId);

}
