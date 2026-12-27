/**
 * LeetCode 768 — Max Chunks To Make Sorted II (Hard).
 * https://leetcode.com/problems/max-chunks-to-make-sorted-ii/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры [5,4,3,2,1]→1, [2,1,3,4,4]→4 + брутфорс 21 844 массивов (n<=7).
 *
 * ЧТО: разбить arr (с дубликатами) на максимум непрерывных кусков, чтобы
 * сортировка каждого и склейка дали глобально отсортированный массив.
 *
 * ПОЧЕМУ: разрез после i допустим iff max(arr[0..i]) <= min(arr[i+1..n-1]);
 * тогда части независимы. Иначе элемент слева больше элемента справа —
 * при сортировке они перепутаются. Ответ = число допустимых разрезов + 1.
 * Эквивалентно — монотонный стек максимумов кусков.
 *
 * КАК: стек: x >= peek → push(x); иначе mx=pop(), пока peek > x pop(),
 * push(mx). В конце stack.size() — число кусков.
 *
 * МИНИ-ПРИМЕР: [2,1,3,4,4] → стек [2,3,4,4] → 4 ([2,1],[3],[4],[4]);
 *   [5,4,3,2,1] → всё сливается → стек [5] → 1.
 * Сложность: O(n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class MaxChunksToMakeSortedII {

    /**
     * Максимальное число кусков, сортировка которых даёт глобально отсортированный массив.
     */
    public int maxChunksToSorted(int[] arr) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int x : arr) {
            if (stack.isEmpty() || x >= stack.peek()) {
                stack.push(x);
            } else {
                int mx = stack.pop();
                while (!stack.isEmpty() && stack.peek() > x) {
                    stack.pop();
                }
                stack.push(mx);
            }
        }
        return stack.size();
    }
}
