/**
 * LeetCode 166 — Fraction to Recurring Decimal (Medium).
 * https://leetcode.com/problems/fraction-to-recurring-decimal/
 * Accepted (Java). Арбитр: local-deepseek (исправлена двусмысленность insert → intValue()+"(").
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class FractionToRecurringDecimal {

    /**
     * Задача: десятичная запись дроби; период в скобках.
     *
     * Инсайт: деление в столбик; карта остаток→позиция детектит цикл (повтор остатка
     * = начало периода) → вставляем '(' и ')'. long защищает от -2^31.
     *
     * Время O(d), память O(d).
     */
    public String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) return "0";
        StringBuilder sb = new StringBuilder();
        if ((numerator < 0) ^ (denominator < 0)) sb.append('-');
        long num = Math.abs((long) numerator);
        long den = Math.abs((long) denominator);
        sb.append(num / den);
        long rem = num % den;
        if (rem == 0) return sb.toString();
        sb.append('.');
        Map<Long, Integer> seen = new HashMap<>();
        while (rem != 0) {
            if (seen.containsKey(rem)) {
                sb.insert(seen.get(rem).intValue(), "(");
                sb.append(")");
                break;
            }
            seen.put(rem, sb.length());
            rem *= 10;
            sb.append(rem / den);
            rem %= den;
        }
        return sb.toString();
    }
}
