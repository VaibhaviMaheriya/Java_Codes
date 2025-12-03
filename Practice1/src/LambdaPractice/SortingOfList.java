package LambdaPractice;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortingOfList {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("John", "Alice", "Bob");

        Collections.sort(names,(s1,s2)-> s1.compareTo(s2));
        System.out.println(names);

        Collections.sort(names, (s1,s2)-> Integer.compare(s1.length(),s2.length()));
        System.out.println(names);
    }
}
