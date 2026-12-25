/*
 * Alternative solution by qwen4-multilingual (LeetCode 118. pascals-triangle).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d785fc9c0ffeKkHKc7c40LoZ7q (LC118 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 118: "Треугольник Паскаля".
    // Дано numRows, вернуть первые numRows строк треугольника:
    // края равны 1, каждое внутреннее число — сумма двух чисел над ним.
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            // Каждая строка имеет длину i+1, начинается и заканчивается единицей.
            List<Integer> row = new ArrayList<>(i + 1);
            row.add(1);
            // Внутренние элементы: сумма двух соседних предыдущей строки.
            // Previous = текущая строка минус край; j-й внутренний = prev[j-1] + prev[j].
            if (i > 0) {
                List<Integer> prev = triangle.get(i - 1);
                for (int j = 1; j < i; j++) {
                    row.add(prev.get(j - 1) + prev.get(j));
                }
                row.add(1);
            }
            triangle.add(row);
        }
        return triangle;
    }
    // Идея: строим строка за строкой, каждая опирается только на предыдущую.
    // Сложность: время O(numRows^2) (всего ~n^2/2 элементов), память O(n^2) — вывод.
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классическое построение треугольника Паскаля строка за строкой — крайние элементы равны 1, внутренние — сумма двух соседних из предыдущей строки.
 * Время: O(n²), память: O(n²) (только на вывод).
 * Это стандартный канонический алгоритм, ничего не подглядывал; альтернатив с меньшей асимптотикой не бывает, так как нужно вывести все ~n²/2 элементов.
 */
