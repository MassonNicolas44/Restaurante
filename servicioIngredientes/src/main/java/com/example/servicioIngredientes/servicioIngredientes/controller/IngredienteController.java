package com.example.servicioIngredientes.servicioIngredientes.controller;

import com.example.servicioIngredientes.servicioIngredientes.model.Ingrediente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.servicioIngredientes.servicioIngredientes.service.IIngredienteService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/ingrediente")
public class IngredienteController {

    @Autowired
    private IIngredienteService ingredienteServ;

    @PostMapping("/crear")
    public String saveIngrediente(@RequestBody Ingrediente ingrediente){
        ingredienteServ.saveIngrediente(ingrediente);
        return "Ingrediente creado correctamente";
    }

    @PutMapping("/editar/{idIngrediente}")
    public Object updateIngrediente(@PathVariable  Long idIngrediente,
                                    @RequestBody Ingrediente ingrediente){

        Optional<Ingrediente> ingredienteBuscar=ingredienteServ.updateIngrediente(idIngrediente,ingrediente);

        if(ingredienteBuscar.isEmpty()){
            return "El ingrediente buscado para actualizar, no existe";
        }

        return ingredienteBuscar.get();
    }

    @GetMapping("/buscar")
    public List<Ingrediente> findAllIngrediente(){
        return ingredienteServ.findAllIngrediente();
    }

    @GetMapping("/buscar/{idIngrediente}")
    public Object findIngrediente(@PathVariable Long idIngrediente){

        Optional<Ingrediente> ingredienteBuscar=ingredienteServ.findIngrediente(idIngrediente);

        if(ingredienteBuscar.isEmpty()){
            return "El ingrediente buscado, no existe";
        }

        return ingredienteBuscar.get();
    }


    @DeleteMapping("/eliminar/{idIngrediente}")
    public Object deleteIngrediente(@PathVariable Long idIngrediente){

        Optional<Ingrediente> ingrediente=ingredienteServ.findIngrediente(idIngrediente);

        if(ingrediente.isEmpty()){
            return "El ingrediente buscado, no existe";
        }

        ingredienteServ.deleteIngrediente(idIngrediente);
        return "Ingrediente eliminado correctamente";
    }

    @GetMapping("/buscar/plato/{nombrePlato}")
    public Object findIngredientesPorPlato(@PathVariable String nombrePlato) {

        return ingredienteServ.findIngredientesPorPlato(nombrePlato);
    }


}
