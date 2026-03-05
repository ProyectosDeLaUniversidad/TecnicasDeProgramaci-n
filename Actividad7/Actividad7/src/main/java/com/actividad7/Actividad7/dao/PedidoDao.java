package com.actividad7.Actividad7.dao;

import com.actividad7.Actividad7.entidad.Pedido;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoDao extends CrudRepository<Pedido, Long> {
    List<Pedido> findAll();
}

