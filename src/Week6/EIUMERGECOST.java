package Week6;

import java.util.PriorityQueue;
import java.util.Scanner;

public class EIUMERGECOST {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int n = sc.nextInt();
        PriorityQueue<Long> pq = new PriorityQueue<>();
        for (int i = 0; i < n; i++) {
            pq.add(sc.nextLong());
        }
        long sum = 0;
        while (pq.size() > 1) {
            long temp = pq.poll() + pq.poll();
            sum += temp;
            pq.add(temp);
        }
        System.out.println(sum);
    }
}
