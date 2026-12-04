package Arrays.Leetcode;

import java.util.Scanner;
public class LC1295 {
    public static int findNumbers(int[] arr){
       int cnt = 0;int ans = 0;
       for(int i = 0; i < arr.length; i++){
           cnt = 0;
           int value = arr[i];
           if (value == 0) {
               value = 1;
           }
           while (value != 0){
               cnt++;
               value /= 10;
           }
           if(cnt % 2 == 0){
               ans++;
           }
       }
       return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(findNumbers(arr));
        sc.close();
    }
}
