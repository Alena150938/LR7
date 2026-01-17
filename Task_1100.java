package Timus;


import java.io.*;
import java.util.Arrays;

public class Task_1100 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        int N = Integer.parseInt(br.readLine());
        int[][] teams = new int[N][3];

        for (int i = 0; i < N; i++) {
            String[] parts = br.readLine().split(" ");
            teams[i][0] = Integer.parseInt(parts[0]);
            teams[i][1] = Integer.parseInt(parts[1]);
            teams[i][2] = i;
        }

        Arrays.sort(teams, (a, b) -> {
            if (a[1] != b[1]) {
                return Integer.compare(b[1], a[1]);
            }
            return Integer.compare(a[2], b[2]);
        });

        for (int[] team : teams) {
            pw.println(team[0] + " " + team[1]);
        }

        pw.flush();
    }
}
