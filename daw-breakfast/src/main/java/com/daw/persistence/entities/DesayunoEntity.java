package com.daw.persistence.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
	@Column(nullable = false, length = 30)
	private String nombre;
	
	@NotNull(message = "El precio es obligatorio")
	@DecimalMin(value = "0", inclusive = true, message = "El precio mínimo debe ser 0")
	@Column(nullable = false, columnDefinition = "DECIMAL(5,2)")
	private Double precio;
	

	@Size(max = 265, message = "La url de la imagen no puede superar los 265 caracteres")
	@Column(length = 265)
	private String imagen;
	
    @Column(nullable = false, columnDefinition = "DECIMAL(3,1)")
	private Double puntuacion;
}
