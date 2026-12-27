/**
 * LeetCode 591 — Tag Validator (Hard).
 * https://leetcode.com/problems/tag-validator/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 38 тестов (включая все примеры и крайние случаи) — все прошли.
 *
 * ЧТО: корректная замкнутая система тегов: один корень; имена 1..9 A-Z;
 * вложенность с закрытием в обратном порядке; внутри — теги/текст/CDATA;
 * снаружи корня ничего.
 *
 * ПОЧЕМУ: один проход со стеком имён; 4 типа токенов (CDATA, </, <, текст);
 * после закрытия корня строка обязана закончиться; флаг seenTag.
 *
 * КАК: CDATA — только при непустом стеке, поиск "]]>"; "</" — имя, сверка
 * с вершиной, pop; "<" — имя, push; текст — только при непустом стеке.
 *
 * МИНИ-ПРИМЕР "<DIV>This is the first line <![CDATA[<div>]]></DIV>" → true;
 *   "<DIV>  div tag is not closed  <DIV>" → false (второй DIV вложен, стек не пуст);
 *   "<A></A><B></B>" → false (после корня остался текст).
 *
 * Время O(n), память O(n).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.Deque;

public class TagValidator {

    /**
     * Задача: валидна ли XML-подобная система тегов.
     */
    public boolean isValid(String code) {
        Deque<String> stack = new ArrayDeque<>();
        boolean seenTag = false;
        int n = code.length();
        int i = 0;

        while (i < n) {
            if (code.startsWith("<![CDATA[", i)) {
                if (stack.isEmpty()) return false;
                int end = code.indexOf("]]>", i + 9);
                if (end == -1) return false;
                i = end + 3;
            } else if (code.startsWith("</", i)) {
                int end = code.indexOf('>', i + 2);
                if (end == -1) return false;
                String name = code.substring(i + 2, end);
                if (!isValidName(name)) return false;
                if (stack.isEmpty() || !stack.peek().equals(name)) return false;
                stack.pop();
                i = end + 1;
                if (stack.isEmpty() && i != n) return false;
            } else if (code.charAt(i) == '<') {
                int end = code.indexOf('>', i + 1);
                if (end == -1) return false;
                String name = code.substring(i + 1, end);
                if (!isValidName(name)) return false;
                stack.push(name);
                seenTag = true;
                i = end + 1;
            } else {
                if (stack.isEmpty()) return false;
                i++;
            }
        }

        return stack.isEmpty() && seenTag;
    }

    private boolean isValidName(String name) {
        if (name.length() < 1 || name.length() > 9) return false;
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (c < 'A' || c > 'Z') return false;
        }
        return true;
    }
}
