package com.example.servicioIngredientes.servicioIngredientes.service;

import com.example.servicioIngredientes.servicioIngredientes.model.Ingrediente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.servicioIngredientes.servicioIngredientes.repository.IIngredienteRepository;

import java.util.List;
import java.util.Optional;

@Service
public class IngredienteService implements IIngredienteService {

    @Autowired
    private IIngredienteRepository IngredienteRepo;

    @Override
    public Ingrediente saveIngrediente(Ingrediente ingrediente) {

        ingrediente=IngredienteRepo.save(ingrediente);
        return ingrediente;
    }

    @Override
    public void deleteIngrediente(Long idIngrediente) {
        IngredienteRepo.deleteById(idIngrediente);
    }

    @Override
    public Optional<Ingrediente> updateIngrediente(Long idIngrediente, Ingrediente ingrediente) {

        Optional<Ingrediente> ingre=this.findIngrediente(idIngrediente);

        if(ingre.isPresent()){

            Ingrediente ingredienteExistente=ingre.get();

            ingredienteExistente.setNombreIngrediente(ingrediente.getNombreIngrediente());
            ingredienteExistente.setListaPlatos(ingrediente.getListaPlatos());
            return Optional.of(IngredienteRepo.save(ingredienteExistente));
        }
        return Optional.empty();
    }

    @Override
    public Optional<Ingrediente> findIngrediente(Long idIngrediente) {
        return IngredienteRepo.findById(idIngrediente);
    }

    @Override
    public List<Ingrediente> findAllIngrediente() {
        return IngredienteRepo.findAll();
    }

    @Override
    public List<Ingrediente> findIngredientesPorPlato(String nombrePlato) {
        return IngredienteRepo.findByListaPlatosContaining(nombrePlato);
    }
}
