/*
 * Alternative solution by qwen4-multilingual (LeetCode 376. wiggle-subsequence).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56c3f480ffeDNdN4D15kcvgD5 (LC376 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 376: длина наибольшей «качающейся» подпоследовательности —
    // разности соседних элементов строго чередуются: +, -, +, - ...
    // (нули/равные соседние элементы качание не дают).
    //
    // Жадный подход O(n):
    // up   — длина лучшей подпоследовательности, заканчивающейся на подъёме (nums[i] > nums[i-1]);
    // down — длина лучшей, заканчивающейся на спадке (nums[i] < nums[i-1]).
    // Идея: если текущий элемент больше предыдущего, к «нижнему» состоянию
    // приписываем его (up = down + 1); если меньше — наоборот (down = up + 1);
    // если равен — ни одно состояние не меняем (равенство ломает качание).
    //
    // Сложность: время O(n), память O(1).
    public int wiggleMaxLength(int[] nums) {
        if (nums.length < 2) return nums.length;
        int up = 1, down = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                up = down + 1;      // подъём после спада
            } else if (nums[i] < nums[i - 1]) {
                down = up + 1;      // спад после подъёма
            }
            // равенство: качание не строим, состояния не трогаем
        }
        return Math.max(up, down);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):** Классическая жадная задача на две «качающихся» точки состояния: `up`/`down` — длины лучших чередующихся подпоследовательностей, оканчивающихся подъёмом/спадком. При равенстве элементов состояние не меняется. Время O(n), память O(1). Known technique — стандартный greedy/DP-в-один-проход для Wiggle Subsequence, ничего подглядывать не пришлось.
 */
