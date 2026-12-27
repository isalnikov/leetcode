/**
 * LeetCode 1622 — Fancy Sequence (Hard).
 * https://leetcode.com/problems/fancy-sequence/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * официальный пример (10,26,34,20) + 6000 серий (363 815 операций, включая m=0)
 * против brute-force.
 *
 * ЧТО: класс Fancy: append, addAll, multAll, getIndex mod 1e9+7; m может быть 0.
 *
 * ПОЧЕМУ: ленивое аффинное преобразование actual=mult*raw+add; addAll меняет
 * add, multAll умножает mult/add, append: raw=(val-add)*inv(mult); getIndex =
 * mult*raw+add; m==0: zeroBefore=size, mult=1, add=0 (старые raw=0);
 * O(1) на операции, append O(log MOD).
 *
 * МИНИ-ПРИМЕР: официальный: getIndex → 10, 26, 34, 20.
 * Сложность: O(1) операции, append O(log MOD), память O(n).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class FancyLC1622 {
    private static final long MOD = 1_000_000_007L;
    private final List<Long> raw = new ArrayList<>();
    private long mult = 1L;
    private long add = 0L;
    private int zeroBefore = 0;

    public FancyLC1622() {
    }

    private long modPow(long a, long e) {
        long r = 1L;
        a %= MOD;
        while (e > 0) {
            if ((e & 1L) == 1L) r = r * a % MOD;
            a = a * a % MOD;
            e >>= 1;
        }
        return r;
    }

    public void append(int val) {
        long v = ((val % MOD) + MOD) % MOD;
        long rawVal = (v - add) % MOD;
        if (rawVal < 0) rawVal += MOD;
        rawVal = rawVal * modPow(mult, MOD - 2) % MOD;
        raw.add(rawVal);
    }

    public void addAll(int inc) {
        long v = ((inc % MOD) + MOD) % MOD;
        add = (add + v) % MOD;
    }

    public void multAll(int m) {
        long v = ((m % MOD) + MOD) % MOD;
        if (v == 0L) {
            zeroBefore = raw.size();
            mult = 1L;
            add = 0L;
        } else {
            mult = mult * v % MOD;
            add = add * v % MOD;
        }
    }

    public int getIndex(int idx) {
        if (idx < 0 || idx >= raw.size()) return -1;
        long r = idx < zeroBefore ? 0L : raw.get(idx);
        return (int) ((mult * r + add) % MOD);
    }
}
