package com.daw.persistence.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.daw.persistence.entities.Pizza;

public interface PizzaRepository extends JpaRepository<Pizza, Long>{
	List<Pizza> findByDisponibleTrueOrderByPrecioAsc();

	List<Pizza> findByDisponibleTrueAndNombreContainingIgnoreCase(String nombre);

	@Query("""
	    SELECT p FROM Pizza p
	    WHERE LOWER(p.descripcion) LIKE LOWER(CONCAT('%', :ingrediente, '%'))
	    """)
	List<Pizza> buscarPorIngrediente(@Param("ingrediente") String ingrediente);

	@Query("""
	    SELECT p FROM Pizza p
	    WHERE p.descripcion IS NULL
	       OR LOWER(p.descripcion) NOT LIKE LOWER(CONCAT('%', :ingrediente, '%'))
	    """)
	List<Pizza> buscarSinIngrediente(@Param("ingrediente") String ingrediente);
}
