package com.example.servicioPlatos.servicioPlatos.repository;

import com.example.servicioPlatos.servicioPlatos.model.Plato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface IPlatoRepository extends JpaRepository<Plato, Long> {

    @Query("SELECT p FROM Plato p WHERE p.nombre=:nombre")
    Plato findPlatoByNombre(String nombre);

}
