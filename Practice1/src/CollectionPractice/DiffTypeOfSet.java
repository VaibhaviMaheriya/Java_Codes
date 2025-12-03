package CollectionPractice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class DiffTypeOfSet{
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(14);
        set.add(27);
        set.add(23);
        set.add(84);
        set.add(45);
        LinkedHashSet<Integer> linkedSet = new LinkedHashSet<>();
        linkedSet.add(14);
        linkedSet.add(27);
        linkedSet.add(23);
        linkedSet.add(84);
        linkedSet.add(45);
        TreeSet<Integer> treeSet = new TreeSet<>();
        treeSet.add(14);
        treeSet.add(27);
        treeSet.add(23);
        treeSet.add(84);
        treeSet.add(45);

        System.out.println(set);
        System.out.println(linkedSet);
        System.out.println(treeSet);
    }
}
