package stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MaxFreqStream {
    public static Optional<Map.Entry<Integer, Long>> maxFreq(Integer[] nums) {

        return Arrays.stream(nums)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue());
    }

    public static void main(String[] args) {

        System.out.println("Max repeated is: " + maxFreq(new Integer[]{1,2,2,2,3,3,3,3,3,3}).orElseThrow().getKey());
    }
}
