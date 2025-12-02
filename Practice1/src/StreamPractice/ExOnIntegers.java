package StreamPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ExOnIntegers {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(2,13,10,5,3,6,17));

        List<Integer> filteredList =  list.stream()
                .filter(a -> a%2==0)
                .map(n -> n*n)
                .sorted()
                .toList();

        System.out.println(filteredList);
    }
}
