package com.example.servicioIngredientes.servicioIngredientes.repository;

import com.example.servicioIngredientes.servicioIngredientes.model.Ingrediente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IIngredienteRepository extends JpaRepository<Ingrediente,Long> {

    List<Ingrediente> findByListaPlatosContaining(String nombrePlato);
}
