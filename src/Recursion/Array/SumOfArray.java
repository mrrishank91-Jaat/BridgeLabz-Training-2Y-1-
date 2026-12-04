package Recursion.Array;

public class SumOfArray {
    public static int sum(int arr[], int indx) {
        if(indx == arr.length) {
            return 0;
        }

        int add = sum(arr, indx + 1);
        return add + arr[indx];
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        System.out.println(sum(arr, 0));
    }
}
