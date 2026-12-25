/*
 * Alternative solution by qwen4-multilingual (LeetCode 47. permutations-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a667dfcffeCD8cGPUya7aq90 (LC47 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 47: все УНИКАЛЬНЫЕ перестановки массива, который может содержать дубликаты.
    //
    // Идея (ключевой инсайт): перед обходом сортируем nums.
    // Тогда дубликаты стоят рядом. В позиции i пропускаем nums[i], если nums[i] == nums[i-1]
    // и nums[i-1] ещё НЕ использован в текущей ветке (!used[i-1]) — это гарантирует,
    // что из одинаковых значений всегда выбирается левое, и каждая уникальная
    // перестановка порождается ровно один раз.
    //
    // Сложность: O(n * n!), т.к. уникальных перестановок n! и копирование пути стоит O(n);
    // память O(n) на стек рекурсии + used[] (без учёта результата).
    private final List<List<Integer>> result = new ArrayList<>();
    private final boolean[] used;
    private final int[] cur;
    private final int n;

    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);          // сортировка — обязательное условие пропуска дублей
        n = nums.length;
        used = new boolean[n];
        cur = new int[n];
        backtrack(nums, 0);
        return result;
    }

    private void backtrack(int[] nums, int depth) {
        if (depth == n) {
            List<Integer> perm = new ArrayList<>(n);
            for (int x : cur) perm.add(x);
            result.add(perm);
            return;
        }
        for (int i = 0; i < n; i++) {
            if (used[i]) continue;
            // Пропуск дубликата: предыдущее такое же значение уже использовалось
            // в этом же уровне — иначе получим ту же перестановку повторно.
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            cur[depth] = nums[i];
            backtrack(nums, depth + 1);
            used[i] = false;        // откат (бэктрекинг)
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (по-русски):**
 * - Классический бэктрекинг: сортировка + массив `used[]`, пропуск дублей по правилу `i>0 && nums[i]==nums[i-1] && !used[i-1]`.
 * - Это стандартная/известная техника для этой задачи, ничего не подсматривал — решение по памяти.
 * - Сложность: время O(n·n!) (уникальных перестановок n!), память O(n) на стек и буфер пути.
 * - При n ≤ 8 (максимум 40320 перестановок для [1..8]) работает мгновенно.
 */
