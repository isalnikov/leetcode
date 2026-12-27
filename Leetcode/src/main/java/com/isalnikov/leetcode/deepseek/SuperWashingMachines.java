/**
 * LeetCode 517 — Super Washing Machines (Hard).
 * https://leetcode.com/problems/super-washing-machines/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * BFS 9330 случаев (n<=5, values 0..5) — 0 расхождений.
 *
 * ЧТО: n машин с платьями; 1 ход — 1 платье на соседнюю машину; выровнять
 * всё или -1 (если sum%n!=0).
 *
 * ПОЧЕМУ: target=avg; cur=machines[i]-target; pre=префиксный избыток = поток
 * через границу (i,i+1) → нужно >= |pre| ходов; машина отдаёт ≤1/ход →
 * >= cur ходов. Границы достижимы конвейером → ответ = max max(|pre|,cur).
 *
 * КАК: один проход с pre и максимумом.
 *
 * МИНИ-ПРИМЕР [1,0,5], target=2: cur=(-1,-2,3), pre=(-1,-3,0) →
 *   max = max(1, 3, 3) = 3 (ходы: 2→1; 2→1 и 1→0; 2→1).
 *
 * Время O(n), память O(1).
 */
package com.isalnikov.leetcode.deepseek;

public class SuperWashingMachines {

    /**
     * Задача: минимум ходов (передача 1 платья соседу за ход) для выравнивания.
     */
    public int findMinMoves(int[] machines) {
        int n = machines.length;
        long sum = 0;
        for (int x : machines) sum += x;
        if (sum % n != 0) return -1;
        int target = (int)(sum / n);
        int ans = 0;
        long pre = 0;
        for (int i = 0; i < n; i++) {
            long cur = machines[i] - target;
            pre += cur;
            ans = Math.max(ans, (int) Math.max(Math.abs(pre), cur));
        }
        return ans;
    }
}
