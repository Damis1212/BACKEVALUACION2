package com.test.rickandmorty.backendapi.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "locations")
public class Location {

    @Id
    private Long id;

    private String name;
    private String type;
    private String dimension;
}