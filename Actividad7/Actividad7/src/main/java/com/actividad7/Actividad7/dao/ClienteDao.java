package com.actividad7.Actividad7.dao;

import com.actividad7.Actividad7.entidad.Cliente;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteDao extends CrudRepository<Cliente, Long> {
    List<Cliente> findAll();
}
