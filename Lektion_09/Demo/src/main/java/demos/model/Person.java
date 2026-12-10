package demos.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import dev.langchain4j.model.output.structured.Description;

import java.util.ArrayList;
import java.util.List;

public class Person {
    @JsonProperty(required = true)  // Felet (1) var här -- om jag säger att firstName är obligatoriskt fyller LLM:en i den
    @Description("the person's first name")
    private String firstName;
    @JsonProperty(required = true) // Felet (1) var här -- om jag säger att firstName är obligatoriskt fyller LLM:en i den
    @Description("the person's last name")
    private String lastName;
    @JsonProperty(required = true)  // Jag har lagt till att även ytterligare attribut skall vara obligatoriska
    private int age;
    @JsonProperty(required = true)
    private String city;
    @JsonProperty(required = true)
    private List<String> skills = new ArrayList<>();

    public Person() { }

    public Person(String firstName, String lastName, int age, String city, List<String> skills) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.city = city;
        this.skills = skills;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    @Override
    public String toString() {
        return "Person {" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", city='" + city + '\'' +
                ", skills=" + skills +
                '}';
    }
}
