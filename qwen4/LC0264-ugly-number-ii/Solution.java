/*
 * Alternative solution by qwen4-multilingual (LeetCode 264. ugly-number-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7673ea95ffecihYKahae4OCqc (LC264 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int nthUglyNumber(int n) {
        // Ugly number: positive integer whose prime factors are only 2, 3, 5.
        // 1 is the first ugly number. Need to find the n-th.
        //
        // Idea (three-pointer DP):
        // Every ugly number (after 1) = some previous ugly number * 2, * 3, or * 5.
        // Keep three pointers p2, p3, p5 (starting at 0) — the indices of the ugly
        // numbers whose multiplication by 2, 3, 5 will give the next candidate.
        // On each step take the minimum of the three candidates (this preserves order)
        // and advance all pointers equal to that minimum (this avoids duplicates,
        // e.g. 6 = 2*3 = 3*2).
        //
        // Complexity: O(n) time, O(n) memory.
        int[] ugly = new int[n];
        ugly[0] = 1;
        int p2 = 0, p3 = 0, p5 = 0;
        for (int i = 1; i < n; i++) {
            int a = ugly[p2] * 2;
            int b = ugly[p3] * 3;
            int c = ugly[p5] * 5;
            ugly[i] = Math.min(a, Math.min(b, c));
            if (ugly[i] == a) p2++;
            if (ugly[i] == b) p3++;
            if (ugly[i] == c) p5++;
        }
        return ugly[n - 1];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Подход: классический DP «три указателя» — каждый следующий кандидат — это `ugly[p2]*2`, `ugly[p3]*3` или `ugly[p5]*5`; берём минимум и сдвигаем все указатели, совпавшие с минимумом (это же убирает дубликаты вроде 6=2*3).
 * - Сложность: время O(n), память O(n).
 * - Методизвестный (стандартное решение задачи 264), без подглядывания — типичный паттерн для «равномерного слияния» последовательностей.
 * - n ≤ 1690, ответ помещается в int (максимум 2123366400), переполнения нет.
 */
