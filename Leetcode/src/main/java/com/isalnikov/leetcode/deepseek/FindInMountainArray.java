/**
 * LeetCode 1095 — Find in Mountain Array (Hard, interactive).
 * https://leetcode.com/problems/find-in-mountain-array/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 2, 1, -1 + 20 000 случайных горных массивов против линейного скана,
 * максимум 54 вызова get (лимит 100).
 *
 * ЧТО: горный массив (строго растёт до пика, строго убывает) через интерфейс
 * MountainArray.get/length; вернуть минимальный индекс target или -1;
 * <= 100 вызовов get.
 *
 * ПОЧЕМУ: бинарный поиск пика (get(mid) < get(mid+1) → вправо, иначе влево);
 * поиск target на возрастающем [0,peak] обычным бинарным поиском (даёт
 * минимальный индекс); при неудаче — на убывающем [peak+1,n-1] с обратным
 * сравнением (val > target → вправо, иначе влево). O(log n) вызовов.
 *
 * МИНИ-ПРИМЕР: [1,2,3,4,5,3,1], peak=4: target=3 → 2; target=2 → 1;
 *   target=6 → -1.
 * Сложность: O(log n) время, O(1) память.
 */
package com.isalnikov.leetcode.deepseek;

public class FindInMountainArray {

    /**
     * Интерфейс MountainArray (в судье LeetCode предоставляется платформой).
     */
    public interface MountainArray {
        int get(int index);
        int length();
    }

    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length();

        int lo = 0, hi = n - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (mountainArr.get(mid) < mountainArr.get(mid + 1)) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        int peak = lo;

        lo = 0;
        hi = peak;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int val = mountainArr.get(mid);
            if (val == target) {
                return mid;
            }
            if (val < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        lo = peak + 1;
        hi = n - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int val = mountainArr.get(mid);
            if (val == target) {
                return mid;
            }
            if (val > target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        return -1;
    }
}
