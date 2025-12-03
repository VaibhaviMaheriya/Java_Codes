package FunctionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerToPrintEachItemOfList {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Daniel", "Catherine");

        Consumer<String> print = x-> System.out.println(x);

        names.forEach(print);
    }
}
