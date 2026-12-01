public class SecondLargest {

    public static Integer secondLargest(int[] arr) {

        // Handle null and insufficient input.
        if (arr == null || arr.length < 2) {
            return null;
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        // Traverse the array only once.
        for (int num : arr) {

            if (num > largest) {

                // Previous largest becomes second largest.
                secondLargest = largest;
                largest = num;

            } else if (num < largest && num > secondLargest) {

                // Update second largest if the number is distinct.
                secondLargest = num;
            }
        }

        // Return null if no distinct second largest exists.
        return secondLargest == Integer.MIN_VALUE
                ? null
                : secondLargest;
    }

    public static void main(String[] args) {

        int[] arr = {10, 5, 20, 8, 20, 15};

        Integer result = secondLargest(arr);

        System.out.println("Second largest: " + result);
    }
}