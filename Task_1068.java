package Timus;

import java.util.Scanner;

public class Task_1068 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long N = scanner.nextLong();
        long sum;

        if (N > 0) {
            sum = N * (N + 1) / 2;
        } else {
            long absN = -N;
            sum = 1 - absN * (absN + 1) / 2;
        }

        System.out.println(sum);

        scanner.close();
    }
}
