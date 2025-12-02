package CollectionPractice;

import java.util.HashMap;
import java.util.Map;

public class CRUDusingMap {

    public static void main(String[] args) {
        Map<Integer,String> data = new HashMap<>();

        data.put(101, "Allen");
        data.put(102, "Brian");
        data.put(103, "Celine");
        data.put(104, "Daniel");
        data.put(105, "Erin");

        System.out.println(data);

        data.replace(105,"Ellen");
        System.out.println(data);

        data.remove(105);
        System.out.println(data);

        System.out.println(data.entrySet());
        System.out.println(data.keySet());
        System.out.println(data.values());
    }
}
