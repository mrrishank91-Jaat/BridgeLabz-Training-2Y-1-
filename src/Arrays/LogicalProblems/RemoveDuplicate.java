package Arrays.LogicalProblems;

import java.util.Scanner;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicate {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();

        int arr[] = new int[size];
        for(int i = 0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        duplicateElement(arr);
        sc.close();
    }
    static void duplicateElement(int[] arr) {
        Set<Integer> uniqueValues = new LinkedHashSet<>();
        for (int value : arr) {
            uniqueValues.add(value);
        }
        boolean first = true;
        for (int value : uniqueValues) {
            if (!first) {
                System.out.print(" ");
            }
            System.out.print(value);
            first = false;
        }
    }

}
