package StreamPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ExOnStrings {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("apple","banana","","kiwi","mango",""));

        String res= list.stream().map(str -> str.toUpperCase())
                .filter(str -> !str.isEmpty())
                .sorted()
                .collect(Collectors.joining(","));

        System.out.println(res);
    }
}
