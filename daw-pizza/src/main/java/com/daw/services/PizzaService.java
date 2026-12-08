package com.daw.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.daw.persistence.entities.Pizza;
import com.daw.persistence.repositories.PizzaRepository;
import com.daw.services.dtos.PizzaDTO;
import com.daw.services.exceptions.ResourceNotFoundException;
import com.daw.services.mappers.PizzaMapper;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Validated
@Transactional
public class PizzaService {
	
	private final PizzaRepository pizzaRepository;
	private final PizzaMapper pizzaMapper;
	
	@Transactional(readOnly = true)
	public List<PizzaDTO> findAll(){
		return this.pizzaMapper.toDtos(this.pizzaRepository.findAll());
	}

	@Transactional(readOnly = true)
	public PizzaDTO findById(long idPizza) {
		if(!this.pizzaRepository.existsById(idPizza)) {
			throw new ResourceNotFoundException("Pizza no encontrada con ID: " + idPizza);
		}
		
		return this.pizzaMapper.toDto(this.pizzaRepository.findById(idPizza).get());
	}
	
	public PizzaDTO create(@Valid PizzaDTO dto) {		
		if(dto.getDisponible() == null) {
			dto.setDisponible(true);
		}	
		if(dto.getVegana() == null) {
			dto.setVegana(false);
		}	
		if(dto.getVegetariana() == null) {
			dto.setVegetariana(false);
		}
		
		Pizza entity = this.pizzaMapper.toEntity(dto);
		entity.setId(null);
		
		return this.pizzaMapper.toDto(this.pizzaRepository.save(entity));
	}
	
	public PizzaDTO update(long idPizza, @Valid PizzaDTO inputDto) {		
		
		Pizza pizzaBD = this.pizzaRepository.findById(idPizza)
				.orElseThrow(() -> new ResourceNotFoundException("Pizza no encontrada con ID: " + idPizza));
		
		pizzaBD.setDescripcion(inputDto.getDescripcion());
		pizzaBD.setDisponible(inputDto.getDisponible());
		pizzaBD.setNombre(inputDto.getNombre());
		pizzaBD.setPrecio(inputDto.getPrecio());
		pizzaBD.setVegana(inputDto.getVegana());
		pizzaBD.setBordes(inputDto.getBordes());
		pizzaBD.setVegetariana(inputDto.getVegetariana());
		
		return this.pizzaMapper.toDto(this.pizzaRepository.save(pizzaBD));
	}
	
	public void deleteById(long idPizza) {
		if(!this.pizzaRepository.existsById(idPizza)) {
			throw new ResourceNotFoundException("No se puede eliminar. Pizza no encontrada con ID: " + idPizza);
		}
		
		this.pizzaRepository.deleteById(idPizza);
	}
	
	@Transactional(readOnly = true)
	public List<PizzaDTO> findDisponiblesOrdenadas() {
	    return this.pizzaMapper.toDtos(
	        this.pizzaRepository.findByDisponibleTrueOrderByPrecioAsc()
	    );
	}

	@Transactional(readOnly = true)
	public List<PizzaDTO> findDisponiblesPorNombre(String nombre) {
	    return this.pizzaMapper.toDtos(
	        this.pizzaRepository.findByDisponibleTrueAndNombreContainingIgnoreCase(nombre)
	    );
	}

	@Transactional(readOnly = true)
	public List<PizzaDTO> findPorIngrediente(String ingrediente) {
	    return this.pizzaMapper.toDtos(
	        this.pizzaRepository.buscarPorIngrediente(ingrediente)
	    );
	}

	@Transactional(readOnly = true)
	public List<PizzaDTO> findSinIngrediente(String ingrediente) {
	    return this.pizzaMapper.toDtos(
	        this.pizzaRepository.buscarSinIngrediente(ingrediente)
	    );
	}

}