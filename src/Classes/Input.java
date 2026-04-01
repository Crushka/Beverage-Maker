package Classes;

import java.util.Scanner;

public class Input {
    public Scanner scanner = new Scanner(System.in, "Windows-1251");

    public int inputInt() {
        try {
            int num = scanner.nextInt();
            if (num <= 0) {
                System.out.println("Ошибка! Введите положительное число *-*!");
                return inputInt();
            }
            scanner.nextLine();
            return num;
        } catch (Exception e) {
            System.out.println("Ошибка ввода! Введите число.");
            scanner.nextLine();
            return inputInt();
        }
    }

    public double inputDouble() {
        try {
            double num = scanner.nextDouble();
            if (num <= 0) {
                System.out.println("Ошибка! Введите положительное число *-*!");
                return inputDouble();
            }
            scanner.nextLine();
            return num;
        } catch (Exception e) {
            System.out.println("Ошибка ввода! Введите число.");
            scanner.nextLine();
            return inputDouble();
        }
    }

    public String inputString() {
        String str = scanner.nextLine();
        if (str.isBlank()) {
            System.out.println("Ошибка! Введите непустую строку!");
            return inputString();
        }
        return str;
    }

    public void onClose() {
        try {
            scanner.close();
        } catch (Exception e) {
            System.out.println("Ошибка при закрытии сканнера!");
        }
    }
}
