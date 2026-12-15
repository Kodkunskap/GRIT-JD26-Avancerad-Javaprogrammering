import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StramAPIDemo {

    public static void main() {

        ArrayList<Person> persons = new ArrayList<>(
                List.of(
                        new Person("Martin", 32, Language.JAVA),
                        new Person("Anna", 48, Language.PYTHON),
                        new Person("Tintin", 7, Language.HASKEL),
                        new Person("Lotta", 9, Language.PYTHON),
                        new Person("Ove", 57, Language.JAVASCRIPT),
                        new Person("Sylvia", 67, Language.JAVA)
                )
        );

        // Java developers?
        // filter() - behåller endast element matchar "predicate"
        // toList() -är en terminal operation som samlar ihop data
        List<Person> javaDevs = persons.stream()
                .filter(person -> person.getLanguage() == Language.JAVA)
                .toList();
        System.out.println("Java utvecklare:");
        javaDevs.forEach(System.out::println);

        // Non Java developers - younger than 30?
        List<Person> youngerNonJavaDevs = persons.stream()
                .filter(person -> person.getLanguage() != Language.JAVA)
                .filter(person -> person.getAge() < 30)
                .toList();
        System.out.println("Unga icke javautvecklare:");
        youngerNonJavaDevs.forEach(System.out::println);

        // Lista av åldern av alla icke Java-programmerare. I fallande ordning.
        List<Integer> sortedAges = persons.stream()
                .filter(person -> person.getLanguage() != Language.JAVA)
                .map(person -> person.getAge())
                .sorted()
                .toList();
        System.out.println("Ålder för icke-javaprogrammerare:");
        sortedAges.forEach(System.out::println);


        // Gruppera Personer efter Språk
        // Map<Language, List<Person> >

        Map<Language, List<Person>> groupedByLanguage = persons.stream()
                // intermediates
                .sorted((person1, person2) -> person1.getAge() < person2.getAge() ? -1 : 1)
                // terminal operator
                .collect(Collectors.toMap(
                        person -> person.getLanguage(),  //Person::getLanguage
                        person -> new ArrayList<>(List.of(person)),
                        (existingPersons, newPersons) -> {
                            existingPersons.addAll(newPersons);
                            return existingPersons;
                        }
                ));
        System.out.println("Grouped by language: ");
        groupedByLanguage.keySet().forEach(key -> {
            System.out.print(key + ": ");
            groupedByLanguage.get(key).forEach(
                    person -> System.out.print(person.getName() + " ")
            );
            System.out.println();
        });

    }

}
