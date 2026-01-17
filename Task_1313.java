package Timus;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task_1313 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[][] a = new int[N][N];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        List<Integer> output = new ArrayList<>();

        for (int diag = 0; diag < 2 * N - 1; diag++) {
            int startRow, startCol;

            if (diag < N) {
                startRow = diag;
                startCol = 0;
            } else {
                startRow = N - 1;
                startCol = diag - N + 1;
            }

            int r = startRow;
            int c = startCol;

            while (r >= 0 && c < N) {
                output.add(a[r][c]);
                r--;
                c++;
            }
        }

        for (int i = 0; i < output.size(); i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(output.get(i));
        }
        System.out.println();

        sc.close();
    }
}
