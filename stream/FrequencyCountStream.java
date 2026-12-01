package stream;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyCountStream {
    public  static Map<Integer, Long> countFrequency(List<Integer> nums){

        return  nums.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    static void main() {

        countFrequency(Arrays.asList(1,1,2,2,3,3,3))
                .forEach((a, b) -> System.out.println(a + " count is: " + b));

    }
}
