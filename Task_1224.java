package Timus;

import java.util.Scanner;

public class Task_1224 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long N = scanner.nextLong();
        long M = scanner.nextLong();

        long result;

        if (N == 1 && M == 1) {
            result = 0;
        } else if (N == 1) {
            result = 0;
        } else if (M == 1) {
            result = 1;
        } else {
            result = Math.min(N, M) * 2 - 2;
            if (N > M) {
                result += 1;
            }
        }

        System.out.println(result);
    }
}
