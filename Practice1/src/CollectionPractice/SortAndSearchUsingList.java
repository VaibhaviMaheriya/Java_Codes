package CollectionPractice;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SortAndSearchUsingList {
    public static void main(String[] args) {
        List<Integer> nums =new ArrayList<>(Arrays.asList(8, 12, 2, 12, 7, 5, 23));

        System.out.println(nums);
      //  Collections.sort(numbers);
        List<Integer> sorted =  nums.stream().sorted().toList();

        System.out.println(sorted);

        List<Integer> unique =  nums.stream().sorted().distinct().toList();

        System.out.println(unique);

        int  secondLargest =   nums.stream().distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow();

        System.out.println(secondLargest);
    }
}
