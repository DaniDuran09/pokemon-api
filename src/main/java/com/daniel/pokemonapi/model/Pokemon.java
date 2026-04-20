package com.daniel.pokemonapi.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
public class Pokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String type;

}
