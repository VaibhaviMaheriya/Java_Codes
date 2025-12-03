package CollectionPractice;

import java.util.LinkedList;
import java.util.List;

public class CRUDusingList {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<String>();
        list.add("apple");
        list.add("banana");
        list.add("cherry");
        list.add("mango");
        list.add("apple");
        list.add("kiwi");
        System.out.println(list);

        list.remove("apple");
        list.remove(2);

        System.out.println(list);

        list.add(1,"berries");
        System.out.println(list);

        list.set(2,"cherries");
        System.out.println(list);

        LinkedList<String> list2 = new LinkedList<>();
        list2.add("apple juice");
        list2.add("mango juice");
        System.out.println(list2);

        list.addAll(list2);
        System.out.println(list);

        list.set(6,"banana juice");
        System.out.println(list);
        System.out.println(list2);

        list.removeAll(list2);
        System.out.println(list);
    }
}
