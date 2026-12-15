package Week6;

import java.util.Scanner;

public class EIULIS1{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = sc.nextInt();
        int[] nums = new int[n];
        int[] dp =new int[n];
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
            dp[i] = 1;
            if (i > 0) {
                for (int j = i - 1; j >= 0; j--) {
                    if (nums[j] < nums[i]) {
                        dp[i] = Math.max(dp[i], dp[j] + 1);
                    } 
                }
            }
            if (dp[i] > max) {
                max = dp[i];
            }
        }
        System.out.println(max);
    }
}