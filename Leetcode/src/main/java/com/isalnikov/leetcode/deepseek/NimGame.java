/**
 * LeetCode 292 — Nim Game (Easy).
 * https://leetcode.com/problems/nim-game/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class NimGame {

    /**
     * Задача: Nim — берут 1..3, кто взял последний камень, побеждает; ходим первым.
     *
     * Инсайт: проигрышные позиции кратны 4 → return n % 4 != 0.
     *
     * Время O(1), память O(1).
     */
    public boolean canWinNim(int n) {
        return n % 4 != 0;
    }
}
