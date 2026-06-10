import java.util.Scanner;

// Задание 3, вариант 2 

public class ChooseBestSum {

    public static Integer chooseBestSum(int budget, int k, int[] towns) {
        if (towns == null || towns.length < k) {
            return null;
        }
        int[] best = { -1 };
        combine(towns, k, 0, 0, budget, best);
        return best[0] == -1 ? null : best[0];
    }

    private static void combine(int[] towns, int k, int start, int currentSum,
            int budget, int[] best) {
        if (k == 0) {
            if (currentSum <= budget && currentSum > best[0]) {
                best[0] = currentSum;
            }
            return;
        }
        for (int i = start; i <= towns.length - k; i++) {
            int next = currentSum + towns[i];
            if (next > budget) {
                continue;
            }
            combine(towns, k - 1, i + 1, next, budget, best);
        }
    }

    public static void main(String[] args) {
        int[] ts = { 50, 55, 56, 57, 58 };
        System.out.println("Пример: " + chooseBestSum(163, 3, ts)); // 163

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите бюджет (километров бензина):");
        int budget = Integer.parseInt(scanner.nextLine().trim());

        System.out.println("Введите количество городов для посещения (k):");
        int k = Integer.parseInt(scanner.nextLine().trim());

        System.out.println("Введите список расстояний через пробел (пр. 50 55 57 58 60):");
        String[] parts = scanner.nextLine().trim().split("\\s+");
        int[] towns = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            towns[i] = Integer.parseInt(parts[i]);
        }

        Integer result = chooseBestSum(budget, k, towns);
        if (result == null) {
            System.out.println("Подходящий набор городов не найден.");
        } else {
            System.out.println("Максимальная потраченная сумма бензина: " + result);
        }

        scanner.close();
    }
}