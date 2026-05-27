package Lab;

import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите число ");
        int number = in.nextInt();

        System.out.print("Двоичный вид: ");
        if (number == 0) {
            System.out.println(0);
        } else {
            convertToBinary(number);
        }
    }

    public static void convertToBinary(int n) {
        if (n == 0) return;
        convertToBinary(n / 2);
        System.out.print(n % 2);
    }
}
