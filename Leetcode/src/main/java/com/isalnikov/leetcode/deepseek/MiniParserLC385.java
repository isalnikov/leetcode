/**
 * LeetCode 385 — Mini Parser (Medium).
 * https://leetcode.com/problems/mini-parser/
 * Accepted (Java). Arbiter: оба корректны (ничья) → кандидат B.
 *
 * Standalone-копия: локальный стаб NestedInteger (на LC интерфейс платформы).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;

public class MiniParserLC385 {

    /** Локальный стаб NestedInteger (на LC — платформенный интерфейс). */
    public interface NestedInteger {
        boolean isInteger();
        Integer getInteger();
        List<NestedInteger> getList();
        void add(NestedInteger n);
    }

    static class NI implements NestedInteger {
        private Integer value;
        private List<NestedInteger> list = new ArrayList<>();
        NI() {}
        NI(int v) { value = v; }
        NI(List<NestedInteger> l) { list = l; }
        @Override public boolean isInteger() { return value != null; }
        @Override public Integer getInteger() { return value; }
        @Override public List<NestedInteger> getList() { return list; }
        @Override public void add(NestedInteger n) { list.add(n); }
    }

    /**
     * Задача: разобрать строку вложенных списков ("[123,[456,[789]]]") в NestedInteger.
     *
     * Инсайт: recursive descent с общим указателем pos; '-' и цифры; ',' и ']'.
     *
     * Время O(n), память O(d) на стек рекурсии.
     */
    public static class Solution {
        private int pos;

        public NestedInteger deserialize(String s) {
            pos = 0;
            return parse(s);
        }

        private NestedInteger parse(String s) {
            if (s.charAt(pos) != '[') {
                int start = pos;
                if (s.charAt(pos) == '-') pos++;
                while (pos < s.length() && Character.isDigit(s.charAt(pos))) pos++;
                return new NI(Integer.parseInt(s.substring(start, pos)));
            }
            pos++;
            NestedInteger result = new NI();
            if (s.charAt(pos) == ']') { pos++; return result; }
            while (true) {
                if (s.charAt(pos) == '[') {
                    result.add(parse(s));
                } else {
                    int start = pos;
                    if (s.charAt(pos) == '-') pos++;
                    while (pos < s.length() && Character.isDigit(s.charAt(pos))) pos++;
                    result.add(new NI(Integer.parseInt(s.substring(start, pos))));
                }
                if (pos < s.length() && s.charAt(pos) == ',') { pos++; continue; }
                if (pos < s.length() && s.charAt(pos) == ']') { pos++; break; }
            }
            return result;
        }
    }
}
