package com.daniel.pokemonapi.service;

import com.daniel.pokemonapi.model.Pokemon;
import com.daniel.pokemonapi.repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PokemonService {

    @Autowired
    private PokemonRepository repository;

    public List<Pokemon> getAll(){
        return repository.findAll();
    }

    public Pokemon save(Pokemon pokemon){
        return repository.save(pokemon);
    }
}
