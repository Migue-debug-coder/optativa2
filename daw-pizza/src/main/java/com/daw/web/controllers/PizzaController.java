package com.daw.web.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.daw.services.PizzaService;
import com.daw.services.dtos.PizzaDTO;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/pizzas")
@RequiredArgsConstructor
public class PizzaController {

	private final PizzaService pizzaService;

	@GetMapping
	public ResponseEntity<List<PizzaDTO>> list() {
		return ResponseEntity.ok(this.pizzaService.findAll());
	}

	@GetMapping("/{idPizza}")
	public ResponseEntity<?> findById(@PathVariable long idPizza) {
		return ResponseEntity.ok(this.pizzaService.findById(idPizza));
	}

	@PostMapping
	public ResponseEntity<PizzaDTO> create(@Valid @RequestBody PizzaDTO pizza) {
		return ResponseEntity.status(HttpStatus.CREATED).body(this.pizzaService.create(pizza));
	}

	@PutMapping("/{idPizza}")
	public ResponseEntity<PizzaDTO> update(@PathVariable long idPizza, @Valid @RequestBody PizzaDTO pizza) {
		return ResponseEntity.ok(this.pizzaService.update(idPizza, pizza));
	}

	@DeleteMapping("/{idPizza}")
	public ResponseEntity<PizzaDTO> delete(@PathVariable long idPizza) {
		this.pizzaService.deleteById(idPizza);
		return ResponseEntity.ok().build();
	}
	
	@GetMapping("/disponibles")
	public ResponseEntity<List<PizzaDTO>> disponibles() {
	    return ResponseEntity.ok(this.pizzaService.findDisponiblesOrdenadas());
	}

	@GetMapping("/buscar")
	public ResponseEntity<List<PizzaDTO>> buscarPorNombre(@RequestParam String nombre) {
	    return ResponseEntity.ok(this.pizzaService.findDisponiblesPorNombre(nombre));
	}

	@GetMapping("/ingrediente")
	public ResponseEntity<List<PizzaDTO>> buscarPorIngrediente(@RequestParam String ingrediente) {
	    return ResponseEntity.ok(this.pizzaService.findPorIngrediente(ingrediente));
	}

	@GetMapping("/sin-ingrediente")
	public ResponseEntity<List<PizzaDTO>> buscarSinIngrediente(@RequestParam String ingrediente) {
	    return ResponseEntity.ok(this.pizzaService.findSinIngrediente(ingrediente));
	}
}