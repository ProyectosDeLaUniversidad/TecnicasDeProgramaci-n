package com.actividad7.Actividad7.dao;


import com.actividad7.Actividad7.entidad.Producto;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoDao extends CrudRepository<Producto, Long> {
    List<Producto> findAll();
}