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
@Table(name = "characters")
public class Character {

    @Id
    private Long id;

    @Column(unique = true)
    private String name;

    private String status;
    private String species;
    private String type;
    private String gender;

    @Column(columnDefinition = "TEXT")
    private String image;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "origin_id")
    private Location origin;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "location_id")
    private Location location;

    // ✅ CORRECCIÓN: La relación es con un Set de 'Episode', no de 'Character'.
    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinTable(
            name = "character_episode",
            joinColumns = @JoinColumn(name = "character_id"),
            inverseJoinColumns = @JoinColumn(name = "episode_id")
    )
    @EqualsAndHashCode.Exclude // Evita problemas de recursión
    @ToString.Exclude // Evita problemas de recursión
    private Set<Episode> episodes = new HashSet<>();
}