package com.test.rickandmorty.backendapi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.util.Set; // Importamos Set

@Data
public class CharacterDTO {

    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    private String name;

    @NotBlank(message = "El estado no puede estar vacío")
    private String status;

    @NotBlank(message = "La especie no puede estar vacía")
    private String species;

    @NotBlank(message = "El género no puede estar vacío")
    private String gender;

    private String type; // No es obligatorio

    @NotBlank(message = "El origen no puede estar vacío")
    private String origin;

    @NotBlank(message = "La ubicación no puede estar vacía")
    private String location;

    @NotBlank(message = "La URL de la imagen no puede estar vacía")
    private String image;

    private Set<Long> episodeIds;
}