package CollectionPractice;

import java.util.HashMap;
import java.util.Map;

public class HighestLowestMarks {

    public static void main(String[] args) {

        Map<String, Integer> marks = new HashMap<>();

        marks.put("Alice", 56);
        marks.put("Bob", 36);
        marks.put("Carol", 60);
        marks.put("David", 47);
        marks.put("Eve", 94);

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for(Map.Entry<String, Integer> entry : marks.entrySet()){
            Integer mark = entry.getValue();
            if(mark>highest){
                highest = mark;
            }

            if(mark<lowest){
                lowest = mark;
            }
        }

        System.out.println("Highest Marks : " + highest);
        System.out.println("Lowest marks : " + lowest);

    }
}
