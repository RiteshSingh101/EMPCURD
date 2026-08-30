package com.example.entity;

import org.hibernate.validator.constraints.Length;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "employess")
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	@NotBlank
	@Column(nullable = false)
	private String name;
	
	@Column(unique = true, nullable = false)
	@Email
	@NotBlank
	private String email;
	
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Phone number must be 10 digits and start with 6-9")
	private String phone;
	
	@Column(nullable = false)
	@NotBlank
	private String department;
	
	@Column(nullable = false)
	@Positive
	@NotNull
	private Double salary;
	
	/**
	 * 1. Why use Wrapper classes instead of primitive types?
		For JPA entities, wrapper classes are generally 
		preferred because database columns can contain NULL, while Java primitives cannot.
		for example: int       → can contain 0, 1, 2, 3...
					Integer   → can contain 0, 1, 2, 3... OR null
	 */
}
