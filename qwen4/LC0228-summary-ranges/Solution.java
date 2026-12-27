/*
 * Alternative solution by qwen4-multilingual (LeetCode 228. summary-ranges).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76f75c12ffeI4OZ8q7G0fNK11 (LC228 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// LeetCode 228. Summary Ranges
// Задача: given a sorted unique int array, вернуть минимальный список отрезков:
// одиночное число "n", подряд идущая серия "a->b".
// Идея: идём слева направо, запоминаем начало текущей серии (start).
// Если nums[i] != nums[i-1] + 1 — серия закрылась: добавляем "start"
// или "start->prev" и начинаем новую. Сравнение через long, чтобы не словить
// переполнение при nums[i-1] == Integer.MAX_VALUE.
class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int start = nums[i];
            // Ищем конец текущей серии: пока следующий элемент = текущий + 1
            while (i + 1 < nums.length && (long) nums[i] + 1 == nums[i + 1]) {
                i++;
            }
            if (start == nums[i]) {
                res.add(String.valueOf(start)); // одиночное число
            } else {
                res.add(start + "->" + nums[i]); // серия из >= 2 элементов
            }
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический two-pointer/scan-подход: фиксируем начало серии и сдвигаем, пока элементы подряд идущие; при разрыве закрываем отрезок. Сравнение `(long) nums[i] + 1 == nums[i+1]` защищает от переполнения на границе `Integer.MAX_VALUE`. Сложность: O(n) по времени, O(1) дополнительной памяти (кроме результата). Приём — стандартная задача на границы серий, без подглядываний.
 */
