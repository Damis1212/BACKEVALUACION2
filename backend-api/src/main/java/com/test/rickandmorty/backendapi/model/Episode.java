package com.test.rickandmorty.backendapi.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@Entity
@Table(name = "episodes")
public class Episode {

    @Id
    private Long id;

    private String name;
    private String airDate;
    private String episode;


    @ManyToMany(mappedBy = "episodes")
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<Character> characters = new HashSet<>();
}