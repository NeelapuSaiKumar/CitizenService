package com.example.citizen.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Data
@AllArgsConstructor
public class Citizen {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int citizenId;
    @Pattern(regexp = "^[A-Za-z]+(?: [A-Za-z]+)*$",message = "Citizen Name must contain only alphabets and single spaces, no leading/trailing spaces")
	private String citizenName;
	private int vaccinationId;
}
