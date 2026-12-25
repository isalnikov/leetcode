/*
 * Alternative solution by qwen4-multilingual (LeetCode 239. sliding-window-maximum).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76e1cb43ffeVh3DU3ECpS6YTR (LC239 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        // Задача: для окна размера k, скользящего по массиву слева направо,
        // вернуть максимум на каждой позиции окна.
        //
        // Идея: монотонный дек (убывающий), храним ИНДЕКСЫ.
        // Ключевой инсайт: элементы, которые меньше и старее нового,
        // никогда не могут стать максимумом в будущих окнах — их можно
        // выбросить. Дек хранит кандидатов в порядке убывания значений;
        // максимум всегда в голове.
        //
        // Сложность: O(n) время (каждый индекс добавляется и удаляется
        // из дека не более одного раза), O(k) память.

        int n = nums.length;
        int[] res = new int[n - k + 1];
        ArrayDeque<Integer> deque = new ArrayDeque<>(); // индексы, значения убывают

        for (int i = 0; i < n; i++) {
            // Удаляем из головы индексы, вышедшие за левую границу окна
            if (!deque.isEmpty() && deque.peekFirst() == i - k) {
                deque.pollFirst();
            }
            // Все элементы справа, которые <= текущего, бесполезны — выбрасываем
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);

            // Как окно сформировалось — голова дека и есть индекс максимума
            if (i >= k - 1) {
                res[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):** Классический алгоритм монотонного дека (sliding window maximum) — известная техника, не подглядывал. В дек храним индексы; значения в дек не возрастают, поэтому голова — максимум текущего окна. Из головы удаляем вышедшие за окно индексы, из хвоста — всё, что ≤ текущего элемента. Each element enters/leaves the deque once → время O(n), память O(k).
 */
