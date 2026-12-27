/**
 * LeetCode 134 — Gas Station (Medium).
 * https://leetcode.com/problems/gas-station/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class GasStation {

    /**
     * Задача: найти стартовую станцию для объезда круга (или -1).
     *
     * Инсайт (жадность): один проход — ведём tank и total; при tank<0 переносим
     * start=i+1; если total<0 — газа не хватает, возвращаем -1.
     *
     * Время O(n), память O(1).
     */
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int tank = 0, total = 0, start = 0;
        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            tank += diff;
            total += diff;
            if (tank < 0) { start = i + 1; tank = 0; }
        }
        return total < 0 ? -1 : start;
    }
}
