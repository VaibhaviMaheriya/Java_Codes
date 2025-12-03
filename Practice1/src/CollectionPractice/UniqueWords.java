package CollectionPractice;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class UniqueWords {

    public static void main(String[] args) {

        String sentence = "Java is great and Java is powerful";

        String[] words = sentence.split(" ");

        Set<String> set = new LinkedHashSet<>(Arrays.asList(words));

        System.out.println(set);

    }


}
