package Arrays.Leetcode;

public class LC1389 {
    public static int[] createTargetArray(int[] nums, int[] index) {
        int[] target = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            System.arraycopy(target, index[i], target, index[i] + 1, i - index[i]);
            target[index[i]] = nums[i];
        }
        return target;
    }
}
