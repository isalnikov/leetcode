/**
 * LeetCode 1675 — Minimize Deviation in Array (Hard).
 * https://leetcode.com/problems/minimize-deviation-in-array/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 1, 3, 3 + 10 000 случайных тестов против полного перебора.
 *
 * ЧТО: nums положительные; чётное делим на 2, нечётное умножаем на 2;
 * отклонение = max - min; минимизировать после любых операций.
 *
 * ПОЧЕМУ: стартуем с максимально достижимых значений (нечётное → 2x);
 * max-heap, minVal; пока максимум чётен, делим его на 2 и обновляем ans;
 * стоп на нечётном максимуме; после цикла финальная разность; O(n log n log V).
 *
 * МИНИ-ПРИМЕР: [1,2,3,4] → 1; [4,1,5,20,3] → 3; [2,10,8] → 3.
 * Сложность: O(n log n log V) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Collections;
import java.util.PriorityQueue;

public class MinimizeDeviationInArray {

    public int minimumDeviation(int[] nums) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int minVal = Integer.MAX_VALUE;

        for (int x : nums) {
            if ((x & 1) == 1) {
                x *= 2;
            }
            maxHeap.offer(x);
            minVal = Math.min(minVal, x);
        }

        int ans = Integer.MAX_VALUE;

        while (!maxHeap.isEmpty() && (maxHeap.peek() & 1) == 0) {
            int x = maxHeap.poll();
            ans = Math.min(ans, x - minVal);

            x /= 2;
            minVal = Math.min(minVal, x);
            maxHeap.offer(x);
        }

        ans = Math.min(ans, maxHeap.peek() - minVal);
        return ans;
    }
}
