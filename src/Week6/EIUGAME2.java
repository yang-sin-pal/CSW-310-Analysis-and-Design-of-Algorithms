package Week6;

import java.util.Scanner;

public class EIUGAME2 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int row = sc.nextInt();
        int column = sc.nextInt();
        long[][] matrix = new long[row + 1][column + 1];
        for (int i = 0; i <= row; i++) {
            if (i == 0 ) {
                for (int j = 0; j <= column; j++) {
                    matrix[i][j] = Long.MIN_VALUE;
                }
            } else {
                for (int j = 0; j <= column; j++) {
                    if (j == 0) {
                        matrix[i][j] = Long.MIN_VALUE;
                    } else {
                        matrix[i][j] = sc.nextLong();
                    } 
                }
            }
        }

        matrix[0][1] = 0;
        long[][] ways = new long[row + 1][column + 1]; 
        ways[0][1] = 1;
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= column; j++) {
                matrix[i][j] += Math.max(matrix[i-1][j], matrix[i][j-1]);
                if (matrix[i-1][j] < matrix[i][j-1]) {
                    ways[i][j] = ways[i][j-1];
                } else if (matrix[i-1][j] > matrix[i][j-1]) {
                    ways[i][j] = ways[i-1][j];
                } else {
                    ways[i][j] = (ways[i][j-1] + ways[i-1][j]) % 10000000;
                }
            }
        }
        System.out.println(matrix[row][column] + " " + ways[row][column]);
    }
}
