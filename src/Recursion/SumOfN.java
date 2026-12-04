package Recursion;

public class SumOfN {
    public static int sum(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n < 10) {
            return n;
        }
        return n % 10 + sum(n / 10);
    }

    public static int Sum(int n) {
        return sum(n);
    }
}
