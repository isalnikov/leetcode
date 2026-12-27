/**
 * LeetCode 58 — Length of Last Word (Easy).
 * https://leetcode.com/problems/length-of-last-word/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 */
package com.isalnikov.leetcode.deepseek;

public class LengthOfLastWord {

    /**
     * Задача: длина последнего слова в строке.
     *
     * Инсайт: идём с конца — сначала пропускаем хвостовые пробелы, затем считаем
     * символы до пробела. Без split и копий.
     *
     * Время O(n), память O(1).
     */
    public int lengthOfLastWord(String s) {
        int i = s.length() - 1;
        while (i >= 0 && s.charAt(i) == ' ') i--;
        int len = 0;
        while (i >= 0 && s.charAt(i) != ' ') { len++; i--; }
        return len;
    }
}
