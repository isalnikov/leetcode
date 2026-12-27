/**
 * LeetCode 466 — Count The Repetitions (Hard).
 * https://leetcode.com/problems/count-the-repetitions/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 5000 случайных малых тестов против brute force — 0 расхождений.
 *
 * ЧТО: S1 = s1^n1, S2 = s2^n2; max m, при котором s2^(n2*m) — подпоследовательность S1.
 *
 * ПОЧЕМУ: жадный матчинг (раньше занят символ — больше вариантов дальше)
 * максимален. Состояние после прохода s1 задаётся позицией j в s2; переход
 * детерминирован → при повторе j возникает цикл (cycleLen, gain); остаток n1
 * прокручиваем целыми циклами → O(|s1|·|s2|) вместо O(n1·|s1|).
 *
 * КАК: firstIter[j], firstCnt[j] — первое появление; после прохода при повторе
 * j: cycles=(n1-it)/cycleLen; cnt+=cycles*gain; it+=cycles*cycleLen.
 *
 * МИНИ-ПРИМЕР s1="acb", n1=4, s2="ab", n2=2:
 *   проход 1: j=0,cnt=1,it=1 (запомнили); проход 2: j=0,cnt=2,it=2 →
 *   cycleLen=1, gain=1, cycles=2 → cnt=4, it=4 → ответ 4/2=2.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class CountTheRepetitions {

    /**
     * Задача: max m: s2^(n2*m) — подпоследовательность s1^n1.
     */
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        int len1 = s1.length();
        int len2 = s2.length();
        int j = 0;
        int cnt = 0;
        int it = 0;
        int[] firstIter = new int[len2];
        int[] firstCnt = new int[len2];
        Arrays.fill(firstIter, -1);

        while (it < n1) {
            for (int k = 0; k < len1; k++) {
                if (s1.charAt(k) == s2.charAt(j)) {
                    j++;
                    if (j == len2) {
                        j = 0;
                        cnt++;
                    }
                }
            }
            it++;

            if (it == n1) break;

            if (firstIter[j] != -1) {
                int cycleLen = it - firstIter[j];
                int gain = cnt - firstCnt[j];
                int remaining = n1 - it;
                int cycles = remaining / cycleLen;
                if (cycles > 0) {
                    cnt += cycles * gain;
                    it += cycles * cycleLen;
                }
            } else {
                firstIter[j] = it;
                firstCnt[j] = cnt;
            }
        }

        return cnt / n2;
    }
}
