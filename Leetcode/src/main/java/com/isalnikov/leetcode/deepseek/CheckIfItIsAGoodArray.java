/**
 * LeetCode 1250 — Check If It Is a Good Array (Hard).
 * https://leetcode.com/problems/check-if-it-is-a-good-array/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры true/true/false + 100 000 случайных проверок, n=1e5 — 0 мс.
 *
 * ЧТО: nums положительные; good ⇔ ∃ целые c_i: sum c_i*nums[i] = 1.
 *
 * ПОЧЕМУ: теорема Безу: единица достижима ⇔ НОД всех элементов == 1;
 * подмножество не даёт преимущества (НОД всего делит НОД подмножества).
 *
 * КАК: бегущий НОД по алгоритму Евклида; при g==1 сразу true.
 * МИНИ-ПРИМЕР: [12,5,7,23]: gcd(12,5)=1 → true; [3,6]: gcd=3 → false.
 * Сложность: O(n log A) время, O(1) память.
 */
package com.isalnikov.leetcode.deepseek;

public class CheckIfItIsAGoodArray {

    /**
     * Теорема Безу: good ⇔ gcd(nums) == 1.
     */
    public boolean isGoodArray(int[] nums) {
        int g = 0;
        for (int x : nums) {
            g = gcd(g, x);
            if (g == 1) {
                return true;
            }
        }
        return g == 1;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
