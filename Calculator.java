import java.util.Scanner;

// калькулятор для четырёх действий, на вход строка вида 2 * 6.5
public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("введите выражение (2 числа, между ними +,-,/,*):");
        String line = scanner.nextLine();

        // делим строку по пробелам: число, знак, число
        String[] parts = line.trim().split("\\s+");

        double a;
        double b;

        // если вместо числа ввели что-то другое, будет ошибка
        try {
            a = Double.parseDouble(parts[0]);
            b = Double.parseDouble(parts[2]);
        } catch (NumberFormatException e) {
            System.out.println("ошибка: это не число");
            return;
        }

        String operation = parts[1];
        double result;

        // выбираем действие по знаку
        switch (operation) {
            case "+":
                result = a + b;
                break;
            case "-":
                result = a - b;
                break;
            case "*":
                result = a * b;
                break;
            case "/":
                // на ноль делить нельзя
                if (b == 0) {
                    System.out.println("ошибка: деление на ноль");
                    return;
                }
                result = a / b;
                break;
            default:
                System.out.println("ошибка: неизвестная операция " + operation);
                return;
        }

        System.out.println("результат: " + result);
    }
}