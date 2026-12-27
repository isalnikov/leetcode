/**
 * LeetCode 1224 — Maximum Equal Frequency (Hard).
 * https://leetcode.com/problems/maximum-equal-frequency/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 7, 10 + 20 000 случайных тестов n<=30 против брутфорса.
 *
 * ЧТО: максимальная длина префикса, из которого удалением ровно одного
 * элемента можно получить все равные частоты.
 *
 * ПОЧЕМУ: cnt[val], freqCount[f] (сколько значений с частотой f), maxFreq,
 * distinct; три случая: maxFreq==1; удаление у единственного maxFreq значения
 * (len-maxFreq == (maxFreq-1)*(distinct-1)); удаление единственного значения
 * с частотой 1 (len-1 == maxFreq*(distinct-1)). O(n).
 *
 * МИНИ-ПРИМЕР: [2,2,1,1,5,3,5]: len=7: 2:2,1:2,5:2,3:1 → freqCount[1]=1,
 *   len-1=6 == 2*(4-1) → 7. [1,1,1,2,2,2,3,3,3,4]: len=10 → 9 == 3*3 → 10.
 * Сложность: O(n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class MaximumEqualFrequency {

    /**
     * Один проход с частотными счётчиками и тремя условиями.
     */
    public int maxEqualFreq(int[] nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        int n = nums.length;
        int[] freqCount = new int[n + 1];
        int maxFreq = 0;
        int distinct = 0;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            int oldFreq = cnt.getOrDefault(nums[i], 0);
            if (oldFreq == 0) {
                distinct++;
            } else {
                freqCount[oldFreq]--;
            }
            int newFreq = oldFreq + 1;
            cnt.put(nums[i], newFreq);
            freqCount[newFreq]++;
            maxFreq = Math.max(maxFreq, newFreq);

            int len = i + 1;
            boolean ok = false;
            if (maxFreq == 1) {
                ok = true;
            } else if (freqCount[maxFreq] == 1
                    && len - maxFreq == (maxFreq - 1) * (distinct - 1)) {
                ok = true;
            } else if (freqCount[1] == 1
                    && len - 1 == maxFreq * (distinct - 1)) {
                ok = true;
            }
            if (ok) {
                answer = len;
            }
        }
        return answer;
    }
}
