package FunctionalInterface;

import java.util.function.Function;

public class FunctionToConvertStringToLength {
    public static void main(String[] args) {
        Function<String, Integer> stringLength = s -> s.length();

        System.out.println("Length of 'Hello': "+ stringLength.apply("Hello"));
        System.out.println("Length of 'Programming': " +stringLength.apply("Programming"));
    }
}
