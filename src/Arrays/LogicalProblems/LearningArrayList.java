package Arrays.LogicalProblems;

import java.util.ArrayList;
import java.util.List;

public class LearningArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(0,5);
        list.add(1,2);
        list.add(2,4);
        list.add(3,9);
        list.add(0,100);

        int arr[] = new int[5];

        for(int i=0; i<5; i++){
            arr[i] = list.get(i);
            System.out.print(arr[i] + " 7");
        }
    }
}
