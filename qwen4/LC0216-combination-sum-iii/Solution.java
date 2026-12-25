/*
 * Alternative solution by qwen4-multilingual (LeetCode 216. combination-sum-iii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77103717ffeU2dsj5ERfTyg6c (LC216 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 216: найти все комбинации из k различных чисел 1..9 с суммой n.
    // Идея: классический бэктрекинг — перебираем числа по возрастанию (старт со start),
    // что гарантирует различность и автоматически отсортированные комбинации
    // (без дубликатов перестановок). Отсечения:
    //  - если сумма превысила n — возврат (числа растут, дальше только хуже);
    //  - минимально возможная сумма оставшихся чисел (start + start+1 + ...) > остатка — возврат;
    //  - если k чисел набрано, добавляем комбинацию только при точной сумме n.
    // Сложность: O(C(9,k) * k) по времени, O(k) память на стек (без выхода).
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), k, n, 1);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> current, int k, int remaining, int start) {
        if (current.size() == k) {
            if (remaining == 0) {
                result.add(new ArrayList<>(current));
            }
            return;
        }
        // Числа только по возрастанию: 9 - максимальное возможное значение
        for (int i = start; i <= 9; i++) {
            if (i > remaining) break;            // сумма уже превышена
            if (k - current.size() > 9 - i + 1) break; // не хватит чисел, чтобы добрать k
            current.add(i);
            backtrack(result, current, k, remaining - i, i + 1);
            current.remove(current.size() - 1);  // откат
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: перебор с возвратом (бэктрекинг) по возрастанию чисел от 1 до 9 — каждый следующий элемент больше предыдущего, поэтому комбинации сразу уникальны и отсортированы.
 * - Отсечения: выход, когда текущее число превышает остаток суммы, и когда оставшихся допустимых чисел (от i до 9) не хватает чтобы добрать k элементов.
 * - Сложность: O(C(9, k) · k) ≈ максимум C(9,4)·4 ≈ 500 операций, память O(k).
 * - Teknik: стандартный шаблон "Combination Sum" без подглядываний — чистый перебор с отсечениями.
 */
