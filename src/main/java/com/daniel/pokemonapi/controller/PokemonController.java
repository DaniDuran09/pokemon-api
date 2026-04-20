package com.daniel.pokemonapi.controller;

import com.daniel.pokemonapi.model.Pokemon;
import com.daniel.pokemonapi.service.PokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pokemon")
public class PokemonController {

    @Autowired
    private PokemonService service;

    @GetMapping
    public List<Pokemon> getAll(){
        return service.getAll();
    }

    @PostMapping
    public Pokemon create(@RequestBody Pokemon pokemon){
        return service.save(pokemon);
    }
}
