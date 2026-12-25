/*
 * Alternative solution by qwen4-multilingual (LeetCode 45. jump-game-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a699729ffeUb1veHYOZlwQ0n (LC45 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 45: "Jump Game II".
    // nums[i] — максимальная длина прыжка вперёд из индекса i.
    // Нужно вернуть минимальное число прыжков, чтобы добраться до последнего индекса.
    // Reachable guaranteed — решение всегда существует.

    public int jump(int[] nums) {
        // Жадный обход "по уровням" (по сути BFS без очереди):
        // [0, currentEnd] — все индексы, достижимые за jumps-1 прыжков.
        // Пока идём по уровню, запоминаем farthest — самый дальний
        // индекс следующего уровня. Дошли до currentEnd — один уровень
        // закончилсб, значит нужен ещё один прыжок: jumps++,
        // а currentEnd становится farthest.
        int n = nums.length;
        int jumps = 0, currentEnd = 0, farthest = 0;
        for (int i = 0; i < n - 1; i++) { // последний индекс не обрабатываем: там прыжок уже не нужен
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {        // исчерпали текущий уровень
                jumps++;
                currentEnd = farthest;
                if (currentEnd >= n - 1) break; // уже можно дойти раньше конца
            }
        }
        return jumps;
    }
    // Сложность: время O(n), память O(1).
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Использован классический жадный BFS-подход «по уровням» — стандартное известное решение задачи, без подглядывания.
 * Идея: `currentEnd` — граница достижимости за `jumps` прыжков, `farthest` — самая дальняя точка следующего; при достижении границы добавляем прыжок.
 * Цикл идёт до `n-1`, чтобы не считать лишний «прыжок» на последней позиции.
 * Сложность: O(n) время, O(1) память — оптимально для n ≤ 10⁴.
 */
