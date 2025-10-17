package com.test.rickandmorty.backendapi.controller;

import com.test.rickandmorty.backendapi.dto.CharacterDTO;
import com.test.rickandmorty.backendapi.dto.DataMassiveDTO;
import com.test.rickandmorty.backendapi.service.CharacterService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/characters")
public class CharacterController {

    @Autowired
    private CharacterService characterService;

    @GetMapping
    public ResponseEntity<List<CharacterDTO>> getAllCharacters() {
        List<CharacterDTO> characters = characterService.getAllCharacters();
        return new ResponseEntity<>(characters, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CharacterDTO> createCharacter(@Valid @RequestBody CharacterDTO characterDTO) {
        CharacterDTO createdCharacter = characterService.createCharacter(characterDTO);
        return new ResponseEntity<>(createdCharacter, HttpStatus.CREATED);
    }

    // ✅ MÉTODO AÑADIDO: Endpoint para ACTUALIZAR (EDITAR) un personaje
    @PutMapping("/{id}")
    public ResponseEntity<CharacterDTO> updateCharacter(@PathVariable Long id, @Valid @RequestBody CharacterDTO characterDTO) {
        CharacterDTO updatedCharacter = characterService.updateCharacter(id, characterDTO);
        return new ResponseEntity<>(updatedCharacter, HttpStatus.OK); // Devuelve 200 OK
    }

    // ✅ MÉTODO AÑADIDO: Endpoint para ELIMINAR un personaje
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCharacter(@PathVariable Long id) {
        characterService.deleteCharacter(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); // Devuelve 204 No Content
    }
    // Inside your CharacterController.java class

    @PostMapping("/mass-insert")
    public ResponseEntity<Void> massInsert(@RequestBody DataMassiveDTO dataMassiveDTO) {
        characterService.performMassiveInsert(dataMassiveDTO);
        // For a successful operation that doesn't need to return data, 204 No Content is a good choice.
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}