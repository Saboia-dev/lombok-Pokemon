package com.example.pokemon.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.example.pokemon.entity.Pokemon;
import com.example.pokemon.repository.PokemonRepository;

@Service
public class PokemonService {

    private final PokemonRepository pokemonRepository;

    public PokemonService(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }	

    public List<Pokemon> buscarTodos() {
        return pokemonRepository.findAll();
    }

    public Pokemon buscarPorId(Long id) {
        Optional<Pokemon> pokemon = pokemonRepository.findById(id);
        return pokemon.orElse(null);
    }

    public Pokemon salvar(Pokemon pokemon) {
        return pokemonRepository.save(pokemon);
    }

    public Pokemon atualizar(Long id, Pokemon novoPokemon) {
        Optional<Pokemon> existePokemon = pokemonRepository.findById(id);
        if (existePokemon.isPresent()) {
            novoPokemon.setId(id);
            return pokemonRepository.save(novoPokemon);
        }
        return null;
    }
    public boolean deletar(Long id) {
        Optional<Pokemon> existe = pokemonRepository.findById(id);

        if (existe.isPresent()) {
            pokemonRepository.deleteById(id);
            return true;
        }

        return false;
    }
}