package Timus;

import java.util.Scanner;

public class Task_1005 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        int[] weights = new int[n];
        long totalWeight = 0;

        for (int i = 0; i < n; i++) {
            weights[i] = scanner.nextInt();
            totalWeight += weights[i];
        }

        long minDifference = Long.MAX_VALUE;

        for (int mask = 0; mask < (1 << n); mask++) {
            long sumSubset = 0;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    sumSubset += weights[i];
                }
            }

            long difference = Math.abs(totalWeight - 2 * sumSubset);
            minDifference = Math.min(minDifference, difference);
        }

        System.out.println(minDifference);

        scanner.close();
    }
}
