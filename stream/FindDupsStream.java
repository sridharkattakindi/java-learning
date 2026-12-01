package stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class FindDupsStream {
    public static List<Integer> duplicates(Integer[] nums) {

        return Arrays.stream(nums)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList();
    }

    public static void main(String[] args) {

        duplicates(new Integer[]{1, 1, 2, 2, 3, 3, 3, 3})
                .forEach(System.out::println);
    }
}
