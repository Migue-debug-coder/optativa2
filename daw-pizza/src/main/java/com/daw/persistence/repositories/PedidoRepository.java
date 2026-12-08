package com.daw.persistence.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.daw.persistence.entities.Pedido;
import com.daw.persistence.entities.enums.Metodo;

public interface PedidoRepository extends JpaRepository<Pedido,Long>{
	List<Pedido> findByMetodo(Metodo metodo);

	List<Pedido> findByCliente_Id(Long idCliente);

	List<Pedido> findByFechaGreaterThanEqualAndFechaLessThan(LocalDateTime inicio,LocalDateTime fin);
}
