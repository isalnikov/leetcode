/**
 * LeetCode 273 — Integer to English Words (Hard).
 * https://leetcode.com/problems/integer-to-english-words/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class IntegerToEnglishWords {

    private final String[] below20 = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    private final String[] tens = {"", "Ten", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    private final String[] themes = {"", "Thousand", "Million", "Billion"};

    /**
     * Задача: целое → английские слова (заглавные, одинарные пробелы).
     *
     * Инсайт: группы по 3 цифры + helper; сборка справа налево (вставка слева).
     *
     * Время O(1) (<=4 группы), память O(1).
     */
    public String numberToWords(int num) {
        if (num == 0) return "Zero";
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (num > 0) {
            int group = num % 1000;
            if (group > 0) {
                String groupWords = helper(group);
                String chunk = themes[i].isEmpty() ? groupWords : groupWords + " " + themes[i];
                if (sb.length() == 0) sb.append(chunk);
                else sb.insert(0, chunk + " ");
            }
            num /= 1000;
            i++;
        }
        return sb.toString();
    }

    private String helper(int num) {
        if (num < 20) return below20[num];
        if (num < 100) return tens[num / 10] + (num % 10 > 0 ? " " + below20[num % 10] : "");
        return below20[num / 100] + " Hundred" + (num % 100 > 0 ? " " + helper(num % 100) : "");
    }
}
