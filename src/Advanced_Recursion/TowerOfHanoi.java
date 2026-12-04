package Advanced_Recursion;

public class TowerOfHanoi {
    public static void toh(int n, char source, char helper, char destination){
        if(n == 1){
            System.out.println("move disk 1 from " + source + " to " + destination);
            return;
        }
        toh(n-1, source,destination, helper);
        System.out.println("move disk "+n + " from "+ source + " to " + destination);
        toh(n-1, helper,destination, source);
    }
    public static void main(String[] args) {
        int n = 3;
        toh(n, 'A', 'B', 'C');
    }
}
