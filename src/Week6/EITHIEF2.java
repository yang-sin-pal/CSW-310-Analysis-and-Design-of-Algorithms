package Week6;

import java.util.Scanner;

public class EITHIEF2 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int N = sc.nextInt();
        int P = sc.nextInt();
        int[] weights = new int[N + 1];
        int[] values = new int[N + 1];
        for (int i = 1; i < values.length; i++) {
            weights[i] = sc.nextInt();
            values[i] = sc.nextInt();
        }
        long[][] dp = new long[N + 1][P + 1];
        for (int i = 1; i < N + 1; i++) {
            for (int j = 0; j < P + 1; j++) {
                if (j <  weights[i]) {
                    dp[i][j] = dp[i - 1][j];
                } else {
                    dp[i][j] = Math.max(dp[i-1][j], values[i] + dp[i-1][j- weights[i]]);
                }
            }
        }
        System.out.println(dp[N][P]);
    }
}
