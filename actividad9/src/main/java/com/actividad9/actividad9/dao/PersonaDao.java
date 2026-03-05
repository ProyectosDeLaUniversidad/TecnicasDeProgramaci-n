package com.actividad9.actividad9.dao;

import com.actividad9.actividad9.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonaDao extends JpaRepository<Persona, Integer> {
}
