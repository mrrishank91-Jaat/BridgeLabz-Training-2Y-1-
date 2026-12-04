package Recursion.Array;

public class LinearSearch {
    public static int ls(int[] arr, int x) {
        return ls(arr, x, 0);
    }

    private static int ls(int[] arr, int x, int index) {
        if (index == arr.length) {
            return -1;
        }
        if (arr[index] == x) {
            return index;
        }
        return ls(arr, x, index + 1);
    }
}
