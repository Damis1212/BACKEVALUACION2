package com.test.rickandmorty.backendapi.repository;

import com.test.rickandmorty.backendapi.model.Character;
import com.test.rickandmorty.backendapi.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query; // <-- AÑADE ESTE IMPORT
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CharacterRepository extends JpaRepository<Character, Long> {
    Optional<Character> findByName(String name);

    @Query("SELECT MAX(c.id) FROM Character c")
    Optional<Long> findMaxId();

    // ✅ AÑADE ESTOS DOS MÉTODOS
    long countByOrigin(Location origin);
    long countByLocation(Location location);
}