package HashSet;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Person> people = new HashSet<>();
        Person person = new Person(1);

        people.add(person);
        System.out.println(people.contains(person));

        person.setId(2);
        System.out.println(people.contains(person));

        people.add(person);
        System.out.println(people.size());
    }
}
