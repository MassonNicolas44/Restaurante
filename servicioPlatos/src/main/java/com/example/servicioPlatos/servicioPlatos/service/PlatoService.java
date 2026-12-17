package com.example.servicioPlatos.servicioPlatos.service;

import com.example.servicioPlatos.servicioPlatos.model.IngredienteDTO;
import com.example.servicioPlatos.servicioPlatos.model.Plato;
import com.example.servicioPlatos.servicioPlatos.repository.IPlatoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;


@Service
public class PlatoService implements IPlatoService {

    @Autowired
    private RestTemplate apiConsumir;

    @Autowired
    private IPlatoRepository platoRepo;

    @Value("${ingredientes.url}")
    private String ingredientesUrl;

    @Override
    public Plato savePlato(Plato plato) {

        IngredienteDTO[] ingredientes =apiConsumir.getForObject(ingredientesUrl + "/ingrediente/buscar/plato/" + plato.getNombre(),
                IngredienteDTO[].class);

        if (ingredientes != null && ingredientes.length>0) {
            plato.setListaIngredientes(List.of(ingredientes));
        } else {
            plato.setListaIngredientes(null);
        }
        return platoRepo.save(plato);

    }

    @Override
    public Optional<Plato> updatePlato(Long idOriginal, Plato plato) {

        Optional<Plato> platoBuscar= findPlato(idOriginal);

        if (platoBuscar.isPresent()) {

            Plato platoActualizado=platoBuscar.get();

            platoActualizado.setNombre(plato.getNombre());
            platoActualizado.setDescripcion(plato.getDescripcion());
            platoActualizado.setPrecio(plato.getPrecio());

            IngredienteDTO[] ingredientes = apiConsumir.getForObject(ingredientesUrl + "/ingrediente/buscar/plato/" + plato.getNombre(),
                    IngredienteDTO[].class);

            if (ingredientes != null && ingredientes.length > 0) {
                platoActualizado.setListaIngredientes(Arrays.asList(ingredientes));
            } else {
                platoActualizado.setListaIngredientes(null);
            }

            return Optional.of(platoRepo.save(platoActualizado));
        }

        return Optional.empty();
    }

    @Override
    public void deletePlato(Long idPlato) {
        platoRepo.deleteById(idPlato);
    }

    @Override
    public List<Plato> findAllPlatos() {

        List<Plato> platos = platoRepo.findAll();

        for (Plato plato : platos) {

            IngredienteDTO[] ingredientes = apiConsumir.getForObject(ingredientesUrl + "/ingrediente/buscar/plato/" + plato.getNombre(),
                    IngredienteDTO[].class);

            if (ingredientes != null && ingredientes.length > 0) {
                plato.setListaIngredientes(Arrays.asList(ingredientes));
            }

        }

        return platos;
    }

    @Override
    public Optional<Plato> findPlato(Long idPlato) {

        Optional<Plato> platoBuscar = platoRepo.findById(idPlato);

        if(platoBuscar.isPresent()) {

            Plato plato=platoBuscar.get();

            IngredienteDTO[] ingredientes = apiConsumir.getForObject(ingredientesUrl + "/ingrediente/buscar/plato/" + plato.getNombre(),
                    IngredienteDTO[].class);

            if (ingredientes != null && ingredientes.length > 0) {
                plato.setListaIngredientes(Arrays.asList(ingredientes));
            } else {
                plato.setListaIngredientes(null);
            }

        }

        return platoBuscar;
    }

    @Override
    public Plato findPlatoByNombre(String nombre) {
        return platoRepo.findPlatoByNombre(nombre);
    }

}
