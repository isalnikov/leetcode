/**
 * LeetCode 287 — Find the Duplicate Number (Medium).
 * https://leetcode.com/problems/find-the-duplicate-number/
 * Accepted (Java). Арбитр: local-deepseek (согласованный сброс Floyd; у другого баг зацикливания).
 */
package com.isalnikov.leetcode.deepseek;

public class FindTheDuplicateNumber {

    /**
     * Задача: дубликат в массиве n+1 чисел из [1,n], без изменения, O(1) память.
     *
     * Инсайт (Floyd): массив как список i->nums[i]; вход цикла = дубликат.
     * Фаза 1: встреча; фаза 2: сброс к nums[0] (согласованно с фазой 1), оба по шагу.
     *
     * Время O(n), память O(1).
     */
    public int findDuplicate(int[] nums) {
        int slow = nums[0], fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }
}
