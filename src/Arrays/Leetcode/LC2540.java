package Arrays.Leetcode;
import java.util.Scanner;
public class LC2540 {
    public int getCommon(int[] nums1, int[] nums2) {
        int i = 0; int j = 0;
        while(i<nums1.length && j<nums2.length){
            if(nums1[i] == nums2[j]){
                return nums1[i];
            } else if (nums1[i] < nums2[j]){
                i++;
            } else {
                j++;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] arr1 = new int[n];
        for(int i = 0; i<n; i++){
            arr1[i] = sc.nextInt();
        }
        int[] arr2 = new int[m];
        for(int j = 0; j<m; j++){
            arr2[j] = sc.nextInt();
        }
        System.out.println(new LC2540().getCommon(arr1, arr2));
        sc.close();
    }
}
