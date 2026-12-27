/**
 * LeetCode 810 — Chalkboard XOR Game (Hard).
 * https://leetcode.com/problems/chalkboard-xor-game/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры false/true/true + минимакс-брутфорс 43 757 мультимножеств (n<=10).
 *
 * ЧТО: игроки стирают по одному числу; стёрший до XOR=0 проигрывает;
 * начинающий ход при XOR=0 сразу выигрывает. Выигрывает ли Алиса?
 *
 * ПОЧЕМУ: пусть x = XOR всех, n = длина. x==0 → Алиса выигрывает сразу.
 * x!=0, n чётно: элементов, равных x, не более одного; при чётном n не все
 * равны x → есть безопасный ход a != x, оставляющий Бобу нечётную длину и
 * ненулевой XOR (проигрышная позиция по индукции). x!=0, n нечётно: любой
 * ход либо сразу проигрывает (стёрли x), либо оставляет чётную выигрышную
 * позицию Бобу. Итого: x == 0 || n % 2 == 0.
 *
 * МИНИ-ПРИМЕР: [1,1,2] xor=2, n=3 → false; [0,1] xor=1, n=2 → true;
 *   [1,2,3] xor=0 → true.
 * Сложность: O(n) время, O(1) память.
 */
package com.isalnikov.leetcode.deepseek;

public class ChalkboardXORGame {

    /**
     * Формула игры: XOR == 0 или чётная длина.
     */
    public boolean xorGame(int[] nums) {
        int x = 0;
        for (int v : nums) {
            x ^= v;
        }
        return x == 0 || (nums.length % 2 == 0);
    }
}
