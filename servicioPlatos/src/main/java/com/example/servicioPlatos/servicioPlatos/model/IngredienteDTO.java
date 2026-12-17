package com.example.servicioPlatos.servicioPlatos.model;

import jakarta.persistence.ElementCollection;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class IngredienteDTO {
    private Long idIngrediente;
    private String nombreIngrediente;
    private List<String> listaPlatos;
}
