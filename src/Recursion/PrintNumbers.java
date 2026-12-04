package Recursion;

public class PrintNumbers {
    public static void printInc(int n) {
        printInc(n, 1);
    }

    private static void printInc(int n, int current) {
        if (current > n) {
            return;
        }
        System.out.print(current + " ");
        printInc(n, current + 1);
    }

    public static void main(String[] args) {
        printInc(10);
    }
}
