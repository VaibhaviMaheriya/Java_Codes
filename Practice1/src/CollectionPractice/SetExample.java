package CollectionPractice;

import java.util.HashSet;
import java.util.Set;

public class SetExample {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<Integer>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);

        System.out.println(set);
        Set<Integer> set2 = new HashSet<Integer>();
        set2.add(3);
        set2.add(4);
        set2.add(5);
        set2.add(6);

        System.out.println(set2);

//        set.addAll(set2);
        System.out.println(set);

//        set.retainAll(set2);
        System.out.println(set);

//        set.removeAll(set2);
        System.out.println(set);

    }
}
