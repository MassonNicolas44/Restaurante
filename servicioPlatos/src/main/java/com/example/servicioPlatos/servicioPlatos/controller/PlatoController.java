package com.example.servicioPlatos.servicioPlatos.controller;

import com.example.servicioPlatos.servicioPlatos.model.Plato;
import com.example.servicioPlatos.servicioPlatos.service.PlatoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/plato")
public class PlatoController {

    @Autowired
    private PlatoService platoServ;

    @PostMapping("/crear")
    public Plato savePlato(@RequestBody Plato plato) {
        return platoServ.savePlato(plato);
    }

    @DeleteMapping("/borrar/{idPlato}")
    public Object deletePlato(@PathVariable Long idPlato) {

        Optional<Plato> platoBuscar=platoServ.findPlato(idPlato);

        if (platoBuscar.isEmpty()) {
            return "No se ha encontrado el plato a eliminar.";
        }

        platoServ.deletePlato(idPlato);
        return "Plato eliminado correctamente";
    }

    @PutMapping("/editar/{idPlato}")
    public Object updatePlato(@PathVariable Long idPlato,
                              @RequestBody Plato plato) {

        Optional<Plato> platoActualizado=platoServ.updatePlato(idPlato,plato);

        if (platoActualizado.isEmpty()){
            return "No se a encontrado el plato a actualizar.";
        }

        return platoActualizado.get();
    }

    @GetMapping("/buscar/{id}")
    public Object findPlato(@PathVariable Long id) {

        Optional<Plato> platoBuscar=platoServ.findPlato(id);

        if(platoBuscar.isEmpty()){
            return "El plato buscado, no existe";
        }
        return platoBuscar.get();
    }

    @GetMapping("/buscar/plato/{nombre}")
    public Object findNombrePlato(@PathVariable String nombre){
        return platoServ.findPlatoByNombre(nombre);
    }

    @GetMapping("/buscar")
    public List<Plato> findAllPlatos() {
        return platoServ.findAllPlatos();
    }



}
