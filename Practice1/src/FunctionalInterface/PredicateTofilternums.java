package FunctionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicateTofilternums {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(5, 12, 8, 20, 3, 15);


        Predicate<Integer> greaterthan10 = x -> x>10;

        numbers.stream().filter(greaterthan10).forEach(System.out::println);

    }
}
