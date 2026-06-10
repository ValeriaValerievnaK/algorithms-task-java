import java.util.Scanner;

// Задание 2, вариант 2 

public class RemoveVowels {

    public static String removeVowels(String input) {

        return input.replaceAll("[aeiouyAEIOUYаеёиоуыэюяАЕЁИОУЫЭЮЯ]", "");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите строку:");
        String input = scanner.nextLine();

        System.out.println("Результат: " + removeVowels(input));

        scanner.close();
    }
}