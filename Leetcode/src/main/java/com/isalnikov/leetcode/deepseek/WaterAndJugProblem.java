/**
 * LeetCode 365 — Water and Jug Problem (Medium).
 * https://leetcode.com/problems/water-and-jug-problem/
 * Accepted (Java). Arbiter: оба корректны; выбран кандидат B ((long)-каст).
 */
package com.isalnikov.leetcode.deepseek;

public class WaterAndJugProblem {

    /**
     * Задача: можно ли получить ровно target литров (кувшины x,y).
     *
     * Инсайт (Безу): достижимы кратные НОД(x,y), не превосходящие x+y.
     *
     * Время O(log min(x,y)), память O(1).
     */
    public boolean canMeasureWater(int x, int y, int target) {
        if (target == 0) return true;
        if ((long) x + y < target) return false;
        return target % gcd(x, y) == 0;
    }

    private int gcd(int a, int b) {
        while (b != 0) { int t = a % b; a = b; b = t; }
        return a;
    }
}
