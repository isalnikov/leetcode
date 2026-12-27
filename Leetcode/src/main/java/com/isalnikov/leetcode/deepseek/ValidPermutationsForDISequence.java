/**
 * LeetCode 903 — Valid Permutations for DI Sequence (Hard).
 * https://leetcode.com/problems/valid-permutations-for-di-sequence/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * пример "DID" → 5 + брутфорс всех 254 строк длины 1..7 (до 8! перестановок).
 *
 * ЧТО: s из 'D'/'I' длины n-1; число перестановок 0..n, где D — убывание,
 * I — возрастание; mod 1e9+7.
 *
 * ПОЧЕМУ: DP по рангу последнего элемента dp[t]; при вставке нового ранга j
 * старые ранги >= j сдвигаются: условие 'I' (prev < new) ⇔ t < j, 'D' ⇔ t >= j;
 * newdp[j] = сумма dp[t] по t<j ('I', префиксные) или t>=j ('D', суффиксные);
 * O(n^2); ответ — сумма dp.
 *
 * МИНИ-ПРИМЕР: "DID": [1] → 'D' [1,0] → 'I' [0,1,1] → 'D' [2,2,1,0] → 5.
 * Сложность: O(n^2) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class ValidPermutationsForDISequence {

    /**
     * DP по рангу последнего элемента с префиксными/суффиксными суммами.
     */
    public int numPermsDISequence(String s) {
        final int MOD = 1_000_000_007;
        int[] dp = {1};

        for (int i = 0; i < s.length(); i++) {
            int len = dp.length;
            int[] next = new int[len + 1];

            if (s.charAt(i) == 'I') {
                int prefix = 0;
                for (int j = 0; j <= len; j++) {
                    if (j > 0) {
                        prefix += dp[j - 1];
                        if (prefix >= MOD) {
                            prefix -= MOD;
                        }
                    }
                    next[j] = prefix;
                }
            } else {
                int suffix = 0;
                for (int j = len; j >= 0; j--) {
                    if (j < len) {
                        suffix += dp[j];
                        if (suffix >= MOD) {
                            suffix -= MOD;
                        }
                    }
                    next[j] = suffix;
                }
            }

            dp = next;
        }

        int answer = 0;
        for (int count : dp) {
            answer += count;
            if (answer >= MOD) {
                answer -= MOD;
            }
        }
        return answer;
    }
}
