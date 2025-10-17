package com.test.rickandmorty.backendapi.dto;

import com.test.rickandmorty.backendapi.model.Character;
import com.test.rickandmorty.backendapi.model.Episode;
import com.test.rickandmorty.backendapi.model.Location;
import lombok.Data;

import java.util.List;

@Data
public class DataMassiveDTO {
    private List<Character> characters;
    private List<Location> locations;
    private List<Episode> episodes;
}