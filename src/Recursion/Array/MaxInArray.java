package Recursion.Array;

public class MaxInArray {
    public static int max(int arr[], int indx) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        if (indx < 0 || indx >= arr.length) {
            throw new IllegalArgumentException("Index out of bounds");
        }
        if (indx == arr.length -1){
            return arr[indx];
        }

        int small = max(arr, indx + 1);
        return Math.max(arr[indx], small);
    }

    public static void main(String[] args) {
        System.out.println(max(new int[]{1,2,3,4,5,6,7,8,9,10}, 2));
    }
}
