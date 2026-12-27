/**
 * LeetCode 229 — Majority Element II (Medium).
 * https://leetcode.com/problems/majority-element-ii/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class MajorityElementII {

    /**
     * Задача: элементы, встречающиеся более n/3 раз (не более двух).
     *
     * Инсайт (Boyer-Moore на 2 кандидатов): два прохода — выдвижение кандидатов
     * и верификация частоты (> n/3).
     *
     * Время O(n), память O(1).
     */
    public List<Integer> majorityElement(int[] nums) {
        int cand1 = 0, cand2 = 0;
        int count1 = 0, count2 = 0;
        for (int num : nums) {
            if (count1 > 0 && num == cand1) count1++;
            else if (count2 > 0 && num == cand2) count2++;
            else if (count1 == 0) { cand1 = num; count1 = 1; }
            else if (count2 == 0) { cand2 = num; count2 = 1; }
            else { count1--; count2--; }
        }
        count1 = 0; count2 = 0;
        for (int num : nums) {
            if (num == cand1) count1++;
            else if (num == cand2) count2++;
        }
        List<Integer> result = new ArrayList<>();
        int threshold = nums.length / 3;
        if (count1 > threshold) result.add(cand1);
        if (count2 > threshold) result.add(cand2);
        return result;
    }
}
