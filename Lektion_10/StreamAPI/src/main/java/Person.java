public class Person {

    private String name;
    private int age;
    private Language language;

    public Person() {}

    public Person(String name, int age, Language language) {
        this.name = name;
        this.age = age;
        this.language = language;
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

    public Language getLanguage() {
        return language;
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    @Override
    public String toString() {
        return "Person {" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", language=" + language +
                '}';
    }
}

enum Language {
    JAVA,
    PYTHON,
    KOTLIN,
    JAVASCRIPT,
    HASKEL
};