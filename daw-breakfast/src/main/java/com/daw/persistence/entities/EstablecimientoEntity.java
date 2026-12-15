package com.daw.persistence.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "establecimiento")
@Getter
@Setter
@NoArgsConstructor
public class EstablecimientoEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "La descripción no puede estar vacía")
	@Size(max = 150, message = "La descripción no puede superar los 150 caracteres")
	private String descripcion;
	
	@NotBlank(message = "La ubicación no puede estar vacía")
	@Size(max = 255, message = "La ubicación no puede superar los 255 caracteres")
	@Column(nullable = false, length = 255)
	private String ubicacion;
	
    @Column(nullable = false, columnDefinition = "DECIMAL(3,2)")
	private Double puntuacion;
}
