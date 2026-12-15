package com.daw.persistence.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name = "review")
@Getter
@Setter
@NoArgsConstructor
public class ReviewEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private LocalDate fecha;
	
	@NotNull(message = "El precio es obligatorio")
	@Positive(message = "El precio debe ser positivo")
	@Column(nullable = false,columnDefinition = "DECIMAL(5,2)")
	private Double precio;
	
	@Size(max = 265, message = "La url de la imagen no puede superar los 265 caracteres")
	@Column(nullable = false, columnDefinition = "DECIMAL(5,2)")
	private String imagen;
	
	@NotNull(message = "La puntuación es obligatoria")
	@Min(value = 0, message = "La puntuación mínima es 0")
	@Max(value = 5, message = "La puntuación máxima es 5")
	@Column(nullable = false)
	private Integer puntuacion;
	
	@NotBlank(message = "El nombre del cliente no puede estar vacío")
	@Size(max = 265, message = "La url de la imagen no puede superar los 265 caracteres")
	private String comentarios;
}
