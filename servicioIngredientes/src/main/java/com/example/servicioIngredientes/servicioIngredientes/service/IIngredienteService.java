package com.example.servicioIngredientes.servicioIngredientes.service;

import com.example.servicioIngredientes.servicioIngredientes.model.Ingrediente;

import java.util.List;
import java.util.Optional;


public interface IIngredienteService {

    Ingrediente saveIngrediente(Ingrediente ingrediente);
    void deleteIngrediente(Long idIngrediente);
    Optional<Ingrediente> updateIngrediente(Long idIngrediente, Ingrediente ingrediente);

    Optional<Ingrediente> findIngrediente(Long idIngrediente);
    List<Ingrediente> findAllIngrediente();

    List<Ingrediente> findIngredientesPorPlato(String nombrePlato);
}
