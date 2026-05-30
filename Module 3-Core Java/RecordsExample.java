import java.util.Arrays;
import java.util.List;

record Person(String name, int age) {}

public class RecordsExample {

    public static void main(String[] args) {

        Person p1 = new Person("Ravi", 22);
        Person p2 = new Person("Anu", 17);

        System.out.println(p1);
        System.out.println(p2);

        List<Person> people = Arrays.asList(
                new Person("Ravi", 22),
                new Person("Anu", 17),
                new Person("Kiran", 25)
        );

        System.out.println("People age >= 18:");

        people.stream()
              .filter(p -> p.age() >= 18)
              .forEach(System.out::println);
    }
}