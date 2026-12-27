/**
 * LeetCode 927 — Three Equal Parts (Hard).
 * https://leetcode.com/problems/three-equal-parts/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры + полный перебор 8184 массивов n=3..12 и 30000 случайных против
 * брутфорса. Примечание: первая отправка (2224694996) получила WA из-за
 * границы j-1 вместо j (части: arr[0..i], arr[i+1..j-1], arr[j..n-1]);
 * исправлено → Accepted (2224696420).
 *
 * ЧТО: бинарный arr n<=3*10^4; разрезать на 3 непустые части
 * arr[0..i], arr[i+1..j-1], arr[j..n-1] с равными двоичными значениями
 * (ведущие нули разрешены); вернуть [i,j] или [-1,-1].
 *
 * ПОЧЕМУ: число единиц делится на 3 (0 единиц → [0,n-2]); k=ones/3;
 * начала значащих блоков — pos[0], pos[k], pos[2k]; синхронно сравниваем
 * три хвоста до конца (l==n); ответ [i-1, j] (третья часть начинается с j,
 * включая ведущие нули до pos[2k]).
 *
 * МИНИ-ПРИМЕР: [1,0,1,0,1]: pos=[0,2,4], k=1; arr[0]=arr[2]=arr[4]=1 →
 *   i=1,j=3,l=5 → [0,3] ("1","01","01"). [1,1,0,1,1]: ones=4%3≠0 → [-1,-1].
 * Сложность: O(n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class ThreeEqualParts {

    /**
     * Сравнение трёх хвостов от первых единиц групп.
     */
    public int[] threeEqualParts(int[] arr) {
        int n = arr.length;
        int ones = 0;
        for (int x : arr) {
            ones += x;
        }
        if (ones == 0) {
            return new int[]{0, n - 2};
        }
        if (ones % 3 != 0) {
            return new int[]{-1, -1};
        }
        int k = ones / 3;
        int[] pos = new int[ones];
        int p = 0;
        for (int t = 0; t < n; t++) {
            if (arr[t] == 1) {
                pos[p++] = t;
            }
        }
        int i = pos[0];
        int j = pos[k];
        int l = pos[2 * k];
        while (l < n && arr[i] == arr[j] && arr[j] == arr[l]) {
            i++;
            j++;
            l++;
        }
        if (l == n) {
            return new int[]{i - 1, j};
        }
        return new int[]{-1, -1};
    }
}
