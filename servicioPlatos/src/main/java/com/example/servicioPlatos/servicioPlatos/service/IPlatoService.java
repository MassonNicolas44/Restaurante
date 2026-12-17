package com.example.servicioPlatos.servicioPlatos.service;

import com.example.servicioPlatos.servicioPlatos.model.Plato;

import java.util.List;
import java.util.Optional;

public interface IPlatoService {

    Plato savePlato(Plato plato);
    Optional<Plato> updatePlato(Long idOriginal,Plato plato);
    void deletePlato(Long idPlato);

    List<Plato> findAllPlatos();
    Optional<Plato> findPlato(Long idPlato);

    Plato findPlatoByNombre(String nombre);

}
