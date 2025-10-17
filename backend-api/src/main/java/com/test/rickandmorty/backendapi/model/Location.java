package com.test.rickandmorty.backendapi.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor; // Es útil para JPA

@Data
@NoArgsConstructor // JPA necesita un constructor sin argumentos
@Entity
@Table(name = "locations")
public class Location {

    @Id
    private Long id; // Usaremos el ID que viene de la API de Rick and Morty

    private String name;
    private String type;
    private String dimension;
}