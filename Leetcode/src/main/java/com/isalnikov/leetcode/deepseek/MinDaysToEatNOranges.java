/**
 * LeetCode 1553 — Minimum Number of Days to Eat N Oranges (Hard).
 * https://leetcode.com/problems/minimum-number-of-days-to-eat-n-oranges/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 4, 3 + brute-force DP всех n<=1000, n=2e9 → 32 за 0 мс.
 *
 * ЧТО: n<=2e9; день: съесть 1; если n%2==0 съесть n/2 (остаётся n/2);
 * если n%3==0 съесть 2*(n/3) (остаётся n/3); минимум дней.
 *
 * ПОЧЕМУ: f(n)=min((n%2)+1+f(n/2), (n%3)+1+f(n/3)); база f(0)=0,f(1)=1;
 * мемоизация; O(log^2 n) состояний.
 *
 * МИНИ-ПРИМЕР: n=10 → f(10)=min(1+f(5),2+f(3))=4; n=6 → 3.
 * Сложность: O(log^2 n) время/память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class MinDaysToEatNOranges {

    private final Map<Integer, Integer> memo = new HashMap<>();

    public int minDays(int n) {
        return f(n);
    }

    private int f(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        if (memo.containsKey(n)) return memo.get(n);

        int viaTwo = (n % 2) + 1 + f(n / 2);
        int viaThree = (n % 3) + 1 + f(n / 3);
        int answer = Math.min(viaTwo, viaThree);

        memo.put(n, answer);
        return answer;
    }
}
