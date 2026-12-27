/**
 * LeetCode 319 — Bulb Switcher (Medium).
 * https://leetcode.com/problems/bulb-switcher/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class BulbSwitcher {

    /**
     * Задача: сколько ламп горит после n раундов переключений.
     *
     * Инсайт: лампа k переключается #делителей(k) раз; нечётное число делителей
     * только у полных квадратов → ответ = количество квадратов <= n = floor(sqrt(n)).
     *
     * Время O(1), память O(1).
     */
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
