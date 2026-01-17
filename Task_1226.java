package Timus;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Task_1226 {
public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    PrintWriter pw = new PrintWriter(System.out);

    int M = Integer.parseInt(br.readLine());
    List<Integer> list = new ArrayList<>();

    while (true) {
        int num = Integer.parseInt(br.readLine());
        if (num == -1) break;
        list.add(num);
    }

    int n = list.size();
    Deque<Integer> deque = new ArrayDeque<>();

    for (int i = 0; i < n; i++) {
        if (!deque.isEmpty() && deque.peekFirst() < i - M + 1) {
            deque.pollFirst();
        }

        while (!deque.isEmpty() && list.get(deque.peekLast()) <= list.get(i)) {
            deque.pollLast();
        }

        deque.addLast(i);

        if (i >= M - 1) {
            pw.println(list.get(deque.peekFirst()));
        }
    }

    pw.flush();
}
}
