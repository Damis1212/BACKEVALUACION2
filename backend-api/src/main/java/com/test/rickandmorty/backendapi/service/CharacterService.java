package com.test.rickandmorty.backendapi.service;

import com.test.rickandmorty.backendapi.dto.CharacterDTO;
import com.test.rickandmorty.backendapi.dto.DataMassiveDTO;
import com.test.rickandmorty.backendapi.model.Character;
import com.test.rickandmorty.backendapi.model.Episode;
import com.test.rickandmorty.backendapi.model.Location;
import com.test.rickandmorty.backendapi.repository.CharacterRepository;
import com.test.rickandmorty.backendapi.repository.EpisodeRepository;
import com.test.rickandmorty.backendapi.repository.LocationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CharacterService {

    private static final Logger log = LoggerFactory.getLogger(CharacterService.class);

    @Autowired private CharacterRepository characterRepository;
    @Autowired private LocationRepository locationRepository;
    @Autowired private EpisodeRepository episodeRepository;

    /**
     * Obtiene todos los personajes de la base de datos.
     */
    public List<CharacterDTO> getAllCharacters() {
        log.info("Solicitud para obtener todos los personajes.");
        return characterRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Crea un nuevo personaje.
     */
    @Transactional
    public CharacterDTO createCharacter(CharacterDTO characterDTO) {
        log.info("Iniciando creación de personaje con nombre: {}", characterDTO.getName());

        characterRepository.findByName(characterDTO.getName()).ifPresent(c -> {
            log.warn("Intento de crear personaje con nombre duplicado: {}", characterDTO.getName());
            throw new RuntimeException("Ya existe un personaje con el nombre '" + characterDTO.getName() + "'");
        });

        Character character = convertToEntity(characterDTO);
        Character savedCharacter = characterRepository.save(character);

        log.info("Personaje '{}' creado exitosamente con ID: {}", savedCharacter.getName(), savedCharacter.getId());
        return convertToDTO(savedCharacter);
    }

    /**
     * Actualiza un personaje existente.
     */
    @Transactional
    public CharacterDTO updateCharacter(Long id, CharacterDTO characterDTO) {
        log.info("Iniciando actualización para personaje con ID: {}", id);

        Character existingCharacter = characterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Personaje no encontrado con id: " + id));

        // Actualiza los campos
        existingCharacter.setName(characterDTO.getName());
        existingCharacter.setStatus(characterDTO.getStatus());
        existingCharacter.setSpecies(characterDTO.getSpecies());
        existingCharacter.setGender(characterDTO.getGender());
        existingCharacter.setType(characterDTO.getType());
        existingCharacter.setImage(characterDTO.getImage());
        existingCharacter.setOrigin(findOrCreateLocation(characterDTO.getOrigin()));
        existingCharacter.setLocation(findOrCreateLocation(characterDTO.getLocation()));

        if (characterDTO.getEpisodeIds() != null) {
            Set<Episode> episodes = new HashSet<>(episodeRepository.findAllById(characterDTO.getEpisodeIds()));
            existingCharacter.setEpisodes(episodes);
        } else {
            existingCharacter.getEpisodes().clear();
        }

        Character updatedCharacter = characterRepository.save(existingCharacter);
        log.info("Personaje con ID {} actualizado exitosamente.", id);

        return convertToDTO(updatedCharacter);
    }

    /**
     * Elimina un personaje y limpia las ubicaciones huérfanas.
     */
    @Transactional
    public void deleteCharacter(Long id) {
        log.info("Iniciando eliminación para personaje con ID: {}", id);

        Character characterToDelete = characterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Personaje no encontrado con id: " + id));

        Location origin = characterToDelete.getOrigin();
        Location location = characterToDelete.getLocation();

        characterRepository.delete(characterToDelete);
        log.info("Personaje con ID {} eliminado exitosamente.", id);

        if (origin != null && characterRepository.countByOrigin(origin) == 0) {
            locationRepository.delete(origin);
            log.info("Ubicación de origen huérfana '{}' eliminada.", origin.getName());
        }

        if (location != null && (origin == null || !location.getId().equals(origin.getId())) && characterRepository.countByLocation(location) == 0) {
            locationRepository.delete(location);
            log.info("Ubicación actual huérfana '{}' eliminada.", location.getName());
        }
    }

    // --- Métodos de Ayuda para Conversión (DTO <-> Entidad) ---

    private CharacterDTO convertToDTO(Character character) {
        CharacterDTO dto = new CharacterDTO();
        dto.setId(character.getId());
        dto.setName(character.getName());
        dto.setStatus(character.getStatus());
        dto.setSpecies(character.getSpecies());
        dto.setGender(character.getGender());
        dto.setType(character.getType());
        dto.setImage(character.getImage());
        dto.setOrigin(character.getOrigin() != null ? character.getOrigin().getName() : null);
        dto.setLocation(character.getLocation() != null ? character.getLocation().getName() : null);

        if (character.getEpisodes() != null) {
            dto.setEpisodeIds(character.getEpisodes().stream()
                    .map(Episode::getId)
                    .collect(Collectors.toSet()));
        }
        return dto;
    }

    private Character convertToEntity(CharacterDTO dto) {
        Character character = new Character();

        if (dto.getId() == null) {
            Long newId = characterRepository.findMaxId().orElse(8000L) + 1;
            character.setId(newId);
        } else {
            character.setId(dto.getId());
        }

        character.setName(dto.getName());
        character.setStatus(dto.getStatus());
        character.setSpecies(dto.getSpecies());
        character.setGender(dto.getGender());
        character.setType(dto.getType());
        character.setImage(dto.getImage());
        character.setOrigin(findOrCreateLocation(dto.getOrigin()));
        character.setLocation(findOrCreateLocation(dto.getLocation()));

        if (dto.getEpisodeIds() != null && !dto.getEpisodeIds().isEmpty()) {
            Set<Episode> episodes = new HashSet<>(episodeRepository.findAllById(dto.getEpisodeIds()));
            character.setEpisodes(episodes);
        }
        return character;
    }

    private Location findOrCreateLocation(String name) {
        if (name == null || name.isBlank()) return null;

        return locationRepository.findByName(name).orElseGet(() -> {
            Location newLocation = new Location();
            newLocation.setName(name);

            Long newId = locationRepository.findMaxId().orElse(2000L) + 1;
            newLocation.setId(newId);

            return locationRepository.save(newLocation);
        });
    }
    // Inside your CharacterService.java class

    @Transactional // Ensures that all database operations complete successfully, or none do.
    public void performMassiveInsert(DataMassiveDTO data) {
        log.info("Iniciando proceso de inserción masiva...");

        // 1. Save all locations first, as characters depend on them.
        // The .saveAll() method is highly efficient for saving lists.
        if (data.getLocations() != null && !data.getLocations().isEmpty()) {
            locationRepository.saveAll(data.getLocations());
            log.info("{} ubicaciones guardadas o actualizadas.", data.getLocations().size());
        }

        // 2. Save all episodes.
        if (data.getEpisodes() != null && !data.getEpisodes().isEmpty()) {
            episodeRepository.saveAll(data.getEpisodes());
            log.info("{} episodios guardados o actualizados.", data.getEpisodes().size());
        }

        // 3. Save all characters.
        if (data.getCharacters() != null && !data.getCharacters().isEmpty()) {
            characterRepository.saveAll(data.getCharacters());
            log.info("{} personajes guardados o actualizados.", data.getCharacters().size());
        }

        log.info("Inserción masiva completada exitosamente.");
    }
}