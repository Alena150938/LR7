package Timus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Task_1025 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int K = sc.nextInt();
        List<Integer> needs = new ArrayList<>();

        for (int i = 0; i < K; i++) {
            int n = sc.nextInt();
            needs.add((n + 1) / 2);
        }

        Collections.sort(needs);

        int result = 0;
        for (int i = 0; i < (K + 1) / 2; i++) {
            result += needs.get(i);
        }

        System.out.println(result);

        sc.close();
    }
}
