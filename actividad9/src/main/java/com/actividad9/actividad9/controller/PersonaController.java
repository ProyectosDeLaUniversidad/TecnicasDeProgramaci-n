package com.actividad9.actividad9.controller;

import com.actividad9.actividad9.dao.PersonaDao;
import com.actividad9.actividad9.model.Persona;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;
import java.util.Optional;

@RestController
public class PersonaController {
    @Autowired
    PersonaDao personaDao;

    @GetMapping("/personas")
    private List<Persona> getAllPersonas(){
        return personaDao.findAll();
    }

    @GetMapping("/persona")
    private Optional<Persona> getPersona(int getNumDoc){
        return personaDao.findById(getNumDoc);
    }

    @PostMapping("/persona")
    private ResponseEntity savePersona(@RequestBody Persona persona){
        if (persona.getTipoDoc()=='E'|| persona.getTipoDoc()=='C' || persona.getTipoDoc()=='P'){
            persona.setPriNombre("Huber");
            persona.setSegNombre("Steven");
            persona.setPriApellido("Arroyave");
            persona.setSegApellido("Rojas");
            persona.setEdad(21);
            persona.setTelefono(8605654);
            persona.setDireccion("Jimany");
            persona.setCiudadResi("Santa Rosa");

            personaDao.save(persona);
            return ResponseEntity.ok("Número de documento: "+String.valueOf(persona.getNumDoc())+" tipo de documento: "+persona.getTipoDoc());
        }
        else{
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Tipo de documento no valido");

        }
    }
}

