/**
 * LeetCode 440 — K-th Smallest in Lexicographical Order (Hard).
 * https://leetcode.com/problems/k-th-smallest-in-lexicographical-order/
 * Accepted (Java). Arbiter: выбран кандидат A (qwen4) — первым завершил;
 * 5502 проверки против brute-force, 0 расхождений. B (deepseek) также корректен
 * (505508 проверок, тот же канонический алгоритм).
 *
 * ЧТО: k-е (1-индексация) число в лексикографическом порядке [1, n] при n<=1e9.
 *
 * ПОЧЕМУ (инсайт): лексикографический порядок = pre-order обход десятичного
 * дерева префиксов (дети p — p*10..p*10+9). Не строим все n чисел: на каждом
 * шаге считаем размер поддерева countSteps(cur) за O(log n):
 *   steps <= k → пропускаем всё поддерево (k -= steps, cur++);
 *   иначе → спуск к первому ребёнку (cur *= 10, k--).
 * Глубина <= 10 → O(log^2 n), память O(1). long — от переполнения (10^10).
 *
 * КАК: countSteps(prefix): на глубине d интервал [prefix*10^d,(prefix+1)*10^d);
 * добавляем min(n+1, next) - cur и умножаем оба на 10, пока cur <= n.
 *
 * МИНИ-ПРИМЕР n=13, k=2: cur=1, k=1. countSteps(1,13)=1+4=5 (1; 10,11,12,13).
 *   steps=5 > k=1 → cur=10, k=0 → ответ 10.
 */
package com.isalnikov.leetcode.deepseek;

public class KthSmallestInLexicographicalOrder {

    /**
     * Задача: k-е число в лексикографическом порядке [1, n].
     */
    public int findKthNumber(int n, int k) {
        int cur = 1;
        k--;
        while (k > 0) {
            long steps = countSteps(cur, n);
            if (steps <= k) {
                k -= steps;
                cur++;
            } else {
                cur *= 10;
                k--;
            }
        }
        return cur;
    }

    private long countSteps(long prefix, long n) {
        long cur = prefix, next = prefix + 1;
        long steps = 0;
        while (cur <= n) {
            steps += Math.min(n + 1, next) - cur;
            cur *= 10;
            next *= 10;
        }
        return steps;
    }
}
