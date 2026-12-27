/**
 * LeetCode 315 — Count of Smaller Numbers After Self (Hard).
 * https://leetcode.com/problems/count-of-smaller-numbers-after-self/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CountOfSmallerNumbersAfterSelf {

    /**
     * Задача: для каждого i — количество j>i с nums[j]<nums[i].
     *
     * Инсайт (BIT + сжатие координат, справа налево): ans[i]=query(r-1) (строго меньшие
     * уже вставленные справа); затем update(r,+1).
     *
     * Время O(n log n), память O(n).
     */
    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        int[] unique = nums.clone();
        Arrays.sort(unique);
        int m = 0;
        for (int i = 0; i < n; i++) if (i == 0 || unique[i] != unique[i - 1]) unique[m++] = unique[i];
        int[] bit = new int[m + 1];
        int[] ans = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            int r = Arrays.binarySearch(unique, 0, m, nums[i]) + 1;
            int sum = 0;
            for (int j = r - 1; j > 0; j -= j & -j) sum += bit[j];
            ans[i] = sum;
            for (int j = r; j <= m; j += j & -j) bit[j]++;
        }
        List<Integer> res = new ArrayList<>(n);
        for (int x : ans) res.add(x);
        return res;
    }
}
