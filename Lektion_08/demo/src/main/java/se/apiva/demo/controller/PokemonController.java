package se.apiva.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.apiva.demo.model.Pokemon;
import se.apiva.demo.repository.PokemonRepository;

import java.util.List;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {

    private final PokemonRepository pokemonRepository;

    public PokemonController(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }

    @GetMapping
    public List<Pokemon> getPokemons() {
        return pokemonRepository.findAll();
    }

    @GetMapping("/{name}")
    public ResponseEntity<Pokemon> getPokemon(@PathVariable String name) {
        return pokemonRepository.findByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pokemon> addPokemon(@RequestBody Pokemon pokemon) {
        pokemonRepository.add(pokemon);
        return ResponseEntity.status(HttpStatus.CREATED).body(pokemon);
    }

}
