/*
 * Alternative solution by qwen4-multilingual (LeetCode 77. combinations).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a20dc10ffe5LMPcQcrhvnXWV (LC77 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 77 "Combinations": вернуть все комбинации k чисел из [1..n] в любом порядке.
// Идея: классический бэктрекинг — строим комбинацию, выбирая числа строго по возрастанию
// (чтобы не было дубликатов и перестановок).
// Ключевой инсайт для отсечения (pruning): если из оставшихся чисел [start..n]
// нельзя добрать до k элементов (т.е. n - i + 1 < k - пути.size()), ветка отбрасывается.
// Ещё лучше: начинать цикл не со start, а с n - k + 1, т.к. первым k-1 элементам
// "://" остаётся выбор — итеративно сужаем: на глубине d минимально возможное
// последнее число = n - (k - d) + 1, поэтому i идёт до n - k + d + 1 включительно.
// Сложность: O(k * C(n,k)) — число комбинаций умножить на длину каждой;
// память O(k) без учёта результата.
class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), n, k, 1);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> cur, int n, int k, int start) {
        if (cur.size() == k) {          // набрали k чисел — фиксируем копию
            result.add(new ArrayList<>(cur));
            return;
        }
        // верхняя граница: чтобы ещё осталось k - cur.size() чисел,
        // текущее i не может превышать n - (k - cur.size()) + 1
        int need = k - cur.size();
        for (int i = start; i <= n - need + 1; i++) {
            cur.add(i);
            backtrack(result, cur, n, k, i + 1);
            cur.remove(cur.size() - 1); // откат (backtrack)
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: перебор с возвращением (бэктрекинг), числа выбираются по возрастанию, что исключает дубликаты.
 * Отсечение: цикл идёт только до `n - need + 1`, чтобы всегда оставалось достаточно чисел для добора — это классическая оптимизация задачи 77.
 * Сложность: O(k·C(n,k)) по времени, O(k) дополнительной памяти; при n,k ≤ 20 работает мгновенно.
 * Техника известная (стандартный backtracking + pruning), без подглядываний.
 */
