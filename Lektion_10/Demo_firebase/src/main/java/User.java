/**
 * Enkel POJO som Firebase kan mappa till och från JSON.
 * Firebase kräver en publik konstruktor utan argument samt
 * publika getters och setters (eller publika fält).
 */
public class User {

    private String name;
    private int age;

    public User() {
        // Krävs av Firebase vid snapshot.getValue(User.class)
    }

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "User{name='" + name + "', age=" + age + "}";
    }
}
