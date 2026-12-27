/**
 * LeetCode 278 — First Bad Version (Easy, interactive).
 * https://leetcode.com/problems/first-bad-version/
 * Accepted (Java). На LeetCode класс наследуется от VersionControl (даёт isBadVersion).
 * Здесь — standalone-заглушка для компиляции в репозитории.
 */
package com.isalnikov.leetcode.deepseek;

public class FirstBadVersion {

    // Заглушка: на LeetCode provides VersionControl.
    protected boolean isBadVersion(int version) {
        return version >= 4; // placeholder
    }

    /**
     * Задача: первая плохая версия (все после неё тоже плохие), минимум вызовов API.
     *
     * Инсайт (бинарный поиск по монотонному предикату): isBadVersion(mid) → hi=mid, иначе lo=mid+1.
     *
     * Время O(log n), память O(1).
     */
    public int firstBadVersion(int n) {
        int lo = 1, hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (isBadVersion(mid)) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }
}
