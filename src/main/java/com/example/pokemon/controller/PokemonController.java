package com.example.pokemon.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.pokemon.entity.Pokemon;
import com.example.pokemon.service.PokemonService;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/pokemon")
public class PokemonController {

    private final PokemonService pokemonService;

    public PokemonController(PokemonService service) {
        this.pokemonService = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pokemon> buscarPorId(@PathVariable Long id) {
        Pokemon pokemon = pokemonService.buscarPorId(id);

        if (pokemon != null) {
            return ResponseEntity.ok(pokemon);
        }

        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/")
    public ResponseEntity<List<Pokemon>> listar() {
    	List<Pokemon> Pokemons = pokemonService.buscarTodos();
        return ResponseEntity.ok(Pokemons);
    }

    @PostMapping("/")
    public ResponseEntity<Pokemon> salvar(@RequestBody @Valid Pokemon pokemon) {
        Pokemon novo = pokemonService.salvar(pokemon);
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pokemon> atualizar(@PathVariable Long id,
                                             @RequestBody @Valid Pokemon pokemon) {

        Pokemon atualizado = pokemonService.atualizar(id, pokemon);

        if (atualizado != null) {
            return ResponseEntity.ok(atualizado);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {

        boolean apagou = pokemonService.deletar(id);

        if (apagou) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}