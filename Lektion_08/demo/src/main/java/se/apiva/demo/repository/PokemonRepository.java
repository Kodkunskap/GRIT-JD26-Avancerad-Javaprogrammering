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

        //        return pokemons.stream()
        //                .filter(pokemon -> pokemon.getName().equals(name))
        //                .findFirst();

        for (Pokemon pokemon : pokemons) {
            if(pokemon.getName().equals(name)){
                return Optional.of(pokemon);
            }
        }
        return Optional.empty();
    }

    public synchronized void add(Pokemon pokemon){
        pokemons.add(pokemon);
    }

    public synchronized boolean update(String name, Pokemon pokemon) {
        for (int i = 0; i < pokemons.size(); i++) {
            if(pokemons.get(i).getName().equals(name)) {
                pokemons.set(i, pokemon);
                return true;
            }
        }
        return false;
    }

    public synchronized boolean delete(String name) {
        for (int i = 0; i < pokemons.size(); i++) {
            if(pokemons.get(i).getName().equals(name)) {
                pokemons.remove(i);
                return true;
            }
        }
        return false;
    }

}
