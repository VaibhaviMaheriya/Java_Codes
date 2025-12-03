package StreamPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class example {
    public static void main(String[] args) {

        List<Person> people = new ArrayList<>(Arrays.asList(
               new Person("Alice", 35),
               new Person("Bob", 32),
               new Person("Caline", 42),
               new Person("Eva", 28),
               new Person("Fena",35),
               new Person("Siri", 42)
        ));

        List<Person> olderThan30 = people.stream()
                .filter(p -> p.getAge()>30)
                .collect(Collectors.toList());

        System.out.println(olderThan30);

        String names = people.stream()
                .map(Person::getName)
                .collect(Collectors.joining(","));

        System.out.println(names);


        Map<Integer , List<Person>> groupByAge = people.stream()
                .collect(Collectors.groupingBy(Person::getAge));

        System.out.println(groupByAge);
    }
}
