package Week4;
import java.util.Scanner;

public class EIULOGGING3 {
    static Scanner sc = new Scanner(System.in);
    static long mod = 1000000007;
    public static void main(String[] args) {
        int n = sc.nextInt();
        long[] trees = new long[n];
        for (int i = 0; i < trees.length; i++) {
            trees[i] = sc.nextLong();
        }

        long[] max = new long[n+2];
        long[] ways = new long[n+2];
        ways[0] = 1; 
        ways[1] = 1;

        for (int i = 2; i < max.length; i++) {
            if (max[i-1] > max[i-2] + trees[i-2]) {
                max[i] = max[i-1];
                ways[i] = ways[i-1];
            } else if (max[i-1] < max[i-2] + trees[i-2]) {
                max[i] = max[i-2] + trees[i-2];
                ways[i] = ways[i-2];
            } else {
                max[i] = max[i-1];
                ways[i] = (ways[i-1] + ways[i-2]) % mod;
            }
        }

        System.out.println(max[n+1] + " " + ways[n+1]);
    }
}

        
   
    