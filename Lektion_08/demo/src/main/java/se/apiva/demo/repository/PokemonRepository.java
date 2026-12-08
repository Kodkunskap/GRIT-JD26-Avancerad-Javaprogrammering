package se.apiva.demo.repository;

import org.springframework.stereotype.Repository;
import se.apiva.demo.model.Pokemon;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class PokemonRepository {

    private final List<Pokemon> pokemons = new ArrayList<>();

    public synchronized List<Pokemon> findAll() {
        return List.copyOf(pokemons);
    }

    public synchronized Optional<Pokemon> findByName(String name) {
        return pokemons.stream()
                .filter(pokemon -> pokemon.getName().equals(name))
                .findFirst();
    }

    public synchronized void add(Pokemon pokemon){
        pokemons.add(pokemon);
    }

}
