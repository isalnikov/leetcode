/**
 * LeetCode 1510 — Stone Game IV (Hard).
 * https://leetcode.com/problems/stone-game-iv/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры true/false/true/true + minimax n<=1000, n=100000 → true.
 *
 * ЧТО: куча n камней; ход — убрать ненулевой квадрат; кто не может — проиграл;
 * Алиса первая; вернуть true если выигрывает.
 *
 * ПОЧЕМУ: win[0]=false; win[i]=true если есть квадрат s^2<=i с !win[i-s^2];
 * O(n*sqrt n), O(n).
 *
 * МИНИ-ПРИМЕР: n=1 → true; n=2 → false; n=3 → true; n=4 → true.
 * Сложность: O(n*sqrt n) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class StoneGameIV {

    /**
     * Восходящее ДП по выигрышности позиций.
     */
    public boolean winnerSquareGame(int n) {
        boolean[] win = new boolean[n + 1];
        for (int i = 1; i <= n; i++) {
            for (int s = 1; s * s <= i; s++) {
                if (!win[i - s * s]) {
                    win[i] = true;
                    break;
                }
            }
        }
        return win[n];
    }
}
