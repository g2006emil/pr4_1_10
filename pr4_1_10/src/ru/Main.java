
package ru;

import java.util.Scanner;

public class Main {

    public static long reverse(long n, long result) {

        if (n == 0) {
            return result;
        }

        return reverse(n / 10, result * 10 + n % 10);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число: ");
        long n = scanner.nextLong();
1
        if (n <= 0) {
            System.out.println("Введите натуральное число!");
            return;
        }

        long check = n;

        while (check > 0) {
            if (check % 10 == 0) {
                System.out.println("Число не должно содержать нулей!");
                return;
            }
            check /= 10;
        }

        long result = reverse(n, 0);

        System.out.println("Перевернутое число: " + result);
    }
}
