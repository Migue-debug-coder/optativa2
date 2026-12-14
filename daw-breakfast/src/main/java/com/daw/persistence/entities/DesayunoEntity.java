package com.daw.persistence.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "desayuno")
@Getter
@Setter
@NoArgsConstructor
public class DesayunoEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "El nombre del usuario no puede estar vacío")
	@Size(max = 30, message = "El nombre no puede superar los 30 caracteres")
	private String nombre;
	
	@DecimalMin(value = "0", inclusive = true, message = "El precio mínimo debe ser 0")
	private Double precio;
	
	@NotBlank(message = "La url de la imagen no puede estar vacía")
	@Size(max = 265, message = "La url de la imagen no puede superar los 265 caracteres")
	private String imagen;
	
    @Column(nullable = false, columnDefinition = "DECIMAL(3,1)")
	private Double puntuacion;
}
