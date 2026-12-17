package com.example.servicioPlatos.servicioPlatos.model;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Entity
public class Plato {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long idPlato;
    private String nombre;
    private Double precio;
    private String descripcion;

    @Transient
    //Este atributo existe en el objeto Java, pero no lo guarda en la base de datos
    private List<IngredienteDTO> listaIngredientes;


}
