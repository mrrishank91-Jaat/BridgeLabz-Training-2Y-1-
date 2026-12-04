package Arrays.LogicalProblems;

public class SecondMaxElemnt {
    public static int findSecondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException("Array must contain at least two elements");
        }
        Integer largest = null;
        Integer secondLargest = null;
        for (int value : arr) {
            if (largest == null || value > largest) {
                secondLargest = largest;
                largest = value;
            } else if (value != largest && (secondLargest == null || value > secondLargest)) {
                secondLargest = value;
            }
        }
        if (secondLargest == null) {
            throw new IllegalArgumentException("Array has no distinct second-largest element");
        }
        return secondLargest;
    }
}
