/*
 * Alternative solution by qwen4-multilingual (LeetCode 56. merge-intervals).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a42bc7bffey66fajeEcWzeHw (LC56 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 56 (LeetCode): Merge Intervals — дан массив интервалов intervals[i] = [start, end],
// нужно объединить все пересекающиеся интервалы и вернуть непересекающийся набор.
//
// Идея (ключевой инсайт): если отсортировать интервалы по началу, то пересекающимися
// могут быть только соседние элементы. Идём слева направо: следующий интервал
// перекрывает текущий, если next.start <= cur.end — тогда продлеваем текущий до max(cur.end, next.end).
// Иначе текущий закончен, начинаем новый.
//
// Сложность: время O(n log n) (сортировка + один проход), память O(log n) (сортировка)
// плюс O(n) на результат.
class Solution {
    public int[][] merge(int[][] intervals) {
        // Сортируем по началу интервала (при равных — по концу)
        Arrays.sort(intervals, (a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);

        List<int[]> res = new ArrayList<>();
        int[] cur = intervals[0]; // первый интервал — заведомо начало первой группы
        for (int i = 1; i < intervals.length; i++) {
            int[] next = intervals[i];
            if (next[0] <= cur[1]) {
                // Пересечение: продлеваем текущий интервал
                cur[1] = Math.max(cur[1], next[1]);
            } else {
                // Разрыв: сохраняем текущий и начинаем новый
                res.add(cur);
                cur = next;
            }
        }
        res.add(cur); // не забываем последний интервал

        return res.toArray(new int[res.size()][]);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический подход «сортировка + слитие»: сортируем по `start`, затем одним проходом объединяем соседние интервалы, если `next.start <= cur.end`. Время O(n log n), память O(n) для результата — это оптимально, так как без сортировки задачу решить эффективнее нельзя. Приёмwell-известный, ничего не подглядывал.
 */
