package Week5;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class EIBORE {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        TreeMap<Integer, Long> map = new TreeMap<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int input = sc.nextInt();
            map.put(input, map.getOrDefault(input, 0l) + 1);
        }
        
        int numOfKey = map.entrySet().size();
        int[] keyArr = new int[numOfKey+2];
        int i = 2;
        for (Map.Entry<Integer,Long> entry : map.entrySet()) {
            map.put(entry.getKey(), entry.getValue() * entry.getKey());
            keyArr[i++] = entry.getKey();
        }
        

        long[] maxValues = new long[map.size() + 2];
        i = 2;
        for (Map.Entry<Integer,Long> entry : map.entrySet()) {
            if (keyArr[i] - 1 == keyArr[i-1]) {
                long previous = maxValues[i-1];
                long current = maxValues[i-2] + entry.getValue();
                maxValues[i++] = Math.max(previous, current );
            } else {
                maxValues[i] = maxValues[i-1] + entry.getValue();
                i++;
            }
        }

        System.out.println(maxValues[map.size()+1]);
    }
}
