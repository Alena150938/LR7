package Timus;

import java.util.Scanner;

public class Task_1893 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine().toUpperCase();

        // Разделяем на номер ряда и букву
        int row = Integer.parseInt(input.replaceAll("[A-Z]", ""));
        char seat = input.replaceAll("[0-9]", "").charAt(0);

        String result;

        if (row <= 2) {
            result = (seat == 'A' || seat == 'D') ? "window" :
                    (seat == 'B' || seat == 'C') ? "aisle" : "neither";
        }
        else if (row <= 20) {
            result = (seat == 'A' || seat == 'F') ? "window" :
                    (seat == 'B' || seat == 'C' || seat == 'D' || seat == 'E') ? "aisle" : "neither";
        }
        else if (row <= 65) {
            if (seat == 'A' || seat == 'K') result = "window";
            else if (seat == 'C' || seat == 'D' || seat == 'G' || seat == 'H') result = "aisle";
            else result = "neither";
        }
        else {
            result = "neither";
        }

        System.out.println(result);

        sc.close();
    }
}
