package com.test.rickandmorty.backendapi.repository;

import com.test.rickandmorty.backendapi.model.Episode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EpisodeRepository extends JpaRepository<Episode, Long> {
}