/*
 * Alternative solution by qwen4-multilingual (LeetCode 90. subsets-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a041cf4ffe7fPfC7tcVJgQaW (LC90 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/**
 * LeetCode 90 — Subsets II (Подмножества II).
 * Дан массив nums, который МОЖЕТ содержать дубликаты.
 * Нужно вернуть все уникальные подмножества (булеанскую степень),
 * без повторов.
 *
 * Идея: сортируем массив, чтобы одинаковые элементы стали соседями.
 * При бэктрекинге на каждом уровне, если текущий элемент равен
 * предыдущему И мы не первый в этом уровне (i > start),
 * пропускаем его — иначе получим дубликат подмножества.
 *
 * Сложность: время O(n * 2^n) (генерация + копирование подмножеств),
 * память O(n) на стек рекурсии (кроме вывода).
 */
class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        // Сортировка: дубликаты становятся соседними — ключ к пропуску повторов
        Arrays.sort(nums);
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    // start — индекс начала текущего уровня (от него решаем, можно ли пропустить дубликат)
    private void backtrack(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current)); // каждая фиксация — валидное подмножество
        for (int i = start; i < nums.length; i++) {
            // Пропуск дубликатов: тот же элемент, что и предыдущий, но не начало уровня
            if (i > start && nums[i] == nums[i - 1]) continue;
            current.add(nums[i]);
            backtrack(nums, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Метод: сортировка + классический бэктрекинг с пропуском дубликатов (`i > start && nums[i] == nums[i-1]`) — известный приём для задачи 90.
 * - Сложность: время O(n·2ⁿ), память O(n) на стек (без учёта вывода).
 * - Ничего не подглядывал — стандартное решение, написано с нуля.
 */
