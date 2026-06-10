import java.util.Scanner;

// Задание 1, вариант 2 

public class EmployeeCounter {

    public static int countEmployees(boolean[] visitors) {
        int count = 0;
        for (boolean v : visitors) {
            if (v) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {

        boolean[] example = {
            true, true, true, false, true, true, true, true, true, false,
            true, false, true, false, false, true, true, true, true, true,
            false, false, true, true
        };
        System.out.println("Пример из условия: " + countEmployees(example));

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите массив в формате [1, 0, 1, 1, 1]:");
        String line = scanner.nextLine();

        boolean[] input = parseInput(line);
        System.out.println("Зашло сотрудников: " + countEmployees(input));

        scanner.close();
    }

  
    public static boolean[] parseInput(String line) {
        String cleaned = line.replaceAll("[\\[\\]\\s]", "");
        if (cleaned.isEmpty()) {
            return new boolean[0];
        }
        String[] parts = cleaned.split(",");
        boolean[] result = new boolean[parts.length];
        for (int i = 0; i < parts.length; i++) {
            String p = parts[i].trim();
            result[i] = p.equals("1") || p.equalsIgnoreCase("true");
        }
        return result;
    }
}