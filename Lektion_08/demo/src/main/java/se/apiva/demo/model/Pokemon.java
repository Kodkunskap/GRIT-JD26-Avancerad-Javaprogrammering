package se.apiva.demo.model;

public class Pokemon {

    private String name;
    private Integer hp;
    private PokemonType type;

    public Pokemon() { }

    public Pokemon(String name, Integer hp, PokemonType type) {
        this.name = name;
        this.hp = hp;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getHp() {
        return hp;
    }

    public void setHp(Integer hp) {
        this.hp = hp;
    }

    public PokemonType getType() {
        return type;
    }

    public void setType(PokemonType type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Pokemon {" +
                "name='" + name + '\'' +
                ", hp=" + hp +
                ", type=" + type +
                '}';
    }

    public enum PokemonType {
        GRASS,
        WATER,
        FIRE
    }

}
