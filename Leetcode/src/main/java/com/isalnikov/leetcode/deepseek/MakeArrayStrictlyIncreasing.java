/**
 * LeetCode 1187 — Make Array Strictly Increasing (Hard).
 * https://leetcode.com/problems/make-array-strictly-increasing/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * примеры 1, 2, -1 + 25 000 случайных тестов против перебора, стресс 2000 (~150 мс).
 *
 * ЧТО: заменяем arr1[i] любым элементом arr2; минимум замен до строго
 * возрастающего arr1 или -1; длины <= 2000.
 *
 * ПОЧЕМУ: DP по последнему значению префикса: Map value→minCost; старт {-1:0};
 * для x=arr1[i] из (val,cost): оставить x если x>val; заменить на минимальный
 * arr2[idx]>val (upper_bound, +1). Больший брать невыгодно. Минимум в конце.
 *
 * МИНИ-ПРИМЕР: arr1=[1,5,3,6,7], arr2=[1,2,3,4]: {1:0} → {5:0,2:1} →
 *   {3:1} → {6:1,4:2} → {7:1} → 1.
 * Сложность: O(n * states * log m), states <= n; стресс 2000 ~150 мс.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MakeArrayStrictlyIncreasing {

    /**
     * DP по последнему значению (Map) + upper_bound по arr2.
     */
    public int makeArrayIncreasing(int[] arr1, int[] arr2) {
        int[] arr = Arrays.stream(arr2).distinct().sorted().toArray();
        int m = arr.length;

        Map<Integer, Integer> dp = new HashMap<>();
        dp.put(-1, 0);

        for (int x : arr1) {
            Map<Integer, Integer> ndp = new HashMap<>();
            for (Map.Entry<Integer, Integer> e : dp.entrySet()) {
                int val = e.getKey();
                int cost = e.getValue();
                if (x > val) {
                    ndp.merge(x, cost, Math::min);
                }
                int idx = upperBound(arr, val);
                if (idx < m) {
                    ndp.merge(arr[idx], cost + 1, Math::min);
                }
            }
            dp = ndp;
            if (dp.isEmpty()) return -1;
        }

        int ans = Integer.MAX_VALUE;
        for (int cost : dp.values()) ans = Math.min(ans, cost);
        return ans;
    }

    private int upperBound(int[] arr, int target) {
        int lo = 0, hi = arr.length;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (arr[mid] <= target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }
}
