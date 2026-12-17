package com.example.servicioIngredientes.servicioIngredientes.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Entity
public class Ingrediente {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long idIngrediente;
    private String nombreIngrediente;

    @ElementCollection
    private List<String> listaPlatos;

}
