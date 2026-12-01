package collections;

import java.util.*;

public class CountFrequencyHashMap {

    public  static Map<Integer, Integer> countFrequency(List<Integer> nums){

        Map<Integer, Integer> numCount = new HashMap<>();

        for(var num : nums){
//            int count = numCount.getOrDefault(num, 0);
//            numCount.put(num, count+1);
            numCount.merge(num, 1, Integer::sum);
        }
        return numCount;
    }

    static void main() {

        countFrequency(Arrays.asList(1,1,2,2,3,3,3))
                .forEach((a, b) -> System.out.println(a + " count is: " + b));

    }
}
