/*
 * Alternative solution by qwen4-multilingual (LeetCode 39. combination-sum).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a738b5dffeL691qv4Ds7h48o (LC39 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 39 «Сумма комбинаций»: даны уникальные кандидаты и цель,
// найти все уникальные комбинации с суммой = target.
// Каждый элемент можно использовать НЕОГРАНИЧЕННОЕ число раз.
//
// Идея (бэктрекинг): идём по индексам слева направо; на каждом шаге
// либо берём текущего кандидата и остаёмся на том же индексе
// (разрешаем повторное использование), либо переходим к следующему.
// Переход только вперёд по индексу исключает дубликаты перестановок
// (комбинации строятся в неубывающем порядке индексов).
// Оптимизация: при сортировке — ранний выход, если остаток меньше
// текущего кандидата (дальшие только больше).
//
// Сложность: O(N^(T/M + 1)) — ветвление по глубине ~T/min(candidates),
// N = число кандидатов; память O(T/M) на стек рекурсии.
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] c, int remain, int start,
                           List<Integer> path, List<List<Integer>> result) {
        if (remain == 0) {                 // точное совпадение — фиксируем комбинацию
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < c.length; i++) {
            if (c[i] > remain) break;      // отсортированы: дальше — только больше
            path.add(c[i]);                // берём элемент
            backtrack(c, remain - c[i], i, path, result); // i, а не i+1: разрешаем повтор
            path.remove(path.size() - 1);  // откат
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический бэктрекинг: перебор с движением по индексам вперёд, повтор использование элемента через рекурсию с тем же индексом `i`; сортировка + `break` при `c[i] > remain` дают раннее отсечение. Time ≈ O(N^(T/M+1)), Space O(T/M) на стек. Использована известная техника (стандартный паттерн для LC 39/40/77/78), без подглядываний.
 */
