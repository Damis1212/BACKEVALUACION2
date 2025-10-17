package com.test.rickandmorty.backendapi.repository;

import com.test.rickandmorty.backendapi.model.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query; // <-- AÑADE ESTE IMPORT
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LocationRepository extends JpaRepository<Location, Long> {
    Optional<Location> findByName(String name);

    // ✅ AÑADE ESTA LÍNEA: Busca el ID más grande en la tabla 'locations'
    @Query("SELECT MAX(l.id) FROM Location l")
    Optional<Long> findMaxId();
}