package collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindDuplicatesHashSet {

    public static List<Integer> duplicates(Integer[] nums) {

        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();

        // Identify duplicates while preserving detection order.
        for (Integer num : nums) {

            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }

        // Convert the duplicate set into a list.
        return new ArrayList<>(duplicates);
    }

    public static void main(String[] args) {

        duplicates(new Integer[]{1, 1, 2, 2, 3, 3, 3, 3})
                .forEach(System.out::println);
    }
}