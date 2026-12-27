/**
 * LeetCode 798 — Smallest Rotation with Highest Score (Hard).
 * https://leetcode.com/problems/smallest-rotation-with-highest-score/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 3 и 0 + 20 000 случайных сравнений с O(n^2)-брутфорсом.
 *
 * ЧТО: поворот k (сдвиг влево): на позиции i стоит nums[(i+k)%n].
 * Счёт(k) = #i с nums[(i+k)%n] <= i. Вернуть наименьший k с максимальным счётом.
 *
 * ПОЧЕМУ: элемент из i попадает в (i-k+n)%n; вклад 1 при pos >= a=nums[i].
 * Если a==0 — вклад на всём [0,n-1]. Иначе k<=i: k <= i-a → [0,i-a];
 * k>i: k <= n+i-a → [i+1, min(n-1, n+i-a)]. Копим интервалы разностным
 * массивом за O(n), префиксные суммы дают Score(k); строгое '>' оставляет
 * наименьший k при равенстве.
 *
 * МИНИ-ПРИМЕР: [2,3,1,4,0] → счета k=0..4: 2,3,3,4,3 → max 4 при k=3.
 *   [1,3,0,2,4] → k=0 максимален → 0.
 * Сложность: O(n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class SmallestRotationWithHighestScore {

    /**
     * Разностный массив вкладов элементов по сдвигам k.
     */
    public int bestRotation(int[] nums) {
        int n = nums.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int a = nums[i];
            if (a == 0) {
                diff[0]++;
                diff[n]--;
            } else {
                int left1 = 0;
                int right1 = i - a;
                if (right1 >= left1) {
                    diff[left1]++;
                    diff[right1 + 1]--;
                }
                int left2 = i + 1;
                int right2 = Math.min(n - 1, n + i - a);
                if (left2 <= right2) {
                    diff[left2]++;
                    diff[right2 + 1]--;
                }
            }
        }

        int bestK = 0;
        int bestScore = -1;
        int score = 0;
        for (int k = 0; k < n; k++) {
            score += diff[k];
            if (score > bestScore) {
                bestScore = score;
                bestK = k;
            }
        }
        return bestK;
    }
}
