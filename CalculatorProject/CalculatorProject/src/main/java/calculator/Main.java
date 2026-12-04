package calculator;

import java.util.Scanner;

/**
 * Головний клас програми.
 */
public class Main {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("===== КАЛЬКУЛЯТОР =====");

            System.out.print("Введіть перше число: ");
            double a = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Введіть друге число: ");
            double b = Double.parseDouble(scanner.nextLine().trim());

            System.out.println("\nОберіть операцію:");
            System.out.println("+ - Додавання");
            System.out.println("- - Віднімання");
            System.out.println("* - Множення");
            System.out.println("/ - Ділення");

            System.out.print("Ваша операція: ");
            String operation = scanner.nextLine().trim();

            double result;

            switch (operation) {
                case "+":
                    result = calculator.add(a, b);
                    break;
                case "-":
                    result = calculator.subtract(a, b);
                    break;
                case "*":
                    result = calculator.multiply(a, b);
                    break;
                case "/":
                    result = calculator.divide(a, b);
                    break;
                default:
                    throw new InvalidInputException(
                            "Невідома математична операція."
                    );
            }

            System.out.println("Результат: " + result);

        } catch (NumberFormatException e) {
            System.out.println("Помилка: введіть числа, а не текст.");
        } catch (ArithmeticException e) {
            System.out.println("Арифметична помилка: " + e.getMessage());
        } catch (InvalidInputException e) {
            System.out.println("Помилка введення: " + e.getMessage());
        } finally {
            System.out.println("\nОбробку запиту завершено.");
        }
    }
}
