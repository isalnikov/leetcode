/**
 * LeetCode 17 — Letter Combinations of a Phone Number (Medium).
 * https://leetcode.com/problems/letter-combinations-of-a-phone-number/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class LetterCombinationsOfAPhoneNumber {

    // Таблица букв по цифре: индекс = код символа '0'..'9'.
    private static final String[] MAP = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    /**
     * Задача: по строке цифр 2-9 вернуть все комбинации букв телефонной раскладки.
     *
     * Инсайт (бэктрекинг): идём по разрядам, на каждом перебираем буквы текущей
     * цифры, рекурсивно углубляемся, затем откатываем выбор. Пустой ввод → пустой
     * список (не [""]).
     *
     * Время O(4^n * n), память O(n) (стек рекурсии) + выходной список.
     */
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.isEmpty()) return res;
        backtrack(digits, 0, new StringBuilder(), res);
        return res;
    }

    private void backtrack(String digits, int i, StringBuilder cur, List<String> res) {
        if (i == digits.length()) { res.add(cur.toString()); return; }
        String letters = MAP[digits.charAt(i) - '0'];
        for (int k = 0; k < letters.length(); k++) {
            cur.append(letters.charAt(k));            // выбрать букву
            backtrack(digits, i + 1, cur, res);
            cur.deleteCharAt(cur.length() - 1);       // откат
        }
    }
}
