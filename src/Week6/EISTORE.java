package Week6;

import java.util.Scanner;

public class EISTORE {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int N = sc.nextInt();
        int M = sc.nextInt();
        int[] dp = new int[M+1];
        for (int i = 1; i < dp.length; i++) {
            dp[i] = Integer.MAX_VALUE;
        }
        for (int i = 0; i < N; i++) {
            int value = sc.nextInt();
            for (int j = value; j < M+1; j++) {
                int minItemPurchased = dp[j - value] + 1;
                if(minItemPurchased < 0){
                    minItemPurchased = Integer.MAX_VALUE;
                }
                dp[j] = Math.min(dp[j], minItemPurchased );
            }
        }
        System.out.println(dp[M]);
    }
}