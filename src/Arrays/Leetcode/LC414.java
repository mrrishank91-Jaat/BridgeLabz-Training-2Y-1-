package Arrays.Leetcode;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class LC414 {
    public static int thirdMax(int[] nums) {
        Set<Integer> distinct = new HashSet<>();
        for (int num : nums) {
            distinct.add(num);
        }
        TreeSet<Integer> sorted = new TreeSet<>(distinct);
        if (sorted.size() < 3) {
            return sorted.last();
        }
        return sorted.stream()
                .sorted((a, b) -> Integer.compare(b, a))
                .skip(2)
                .findFirst()
                .orElse(sorted.last());
    }
}