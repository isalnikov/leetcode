/**
 * LeetCode 770 — Basic Calculator IV (Hard).
 * https://leetcode.com/problems/basic-calculator-iv/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 1–5 точно, пример 6 и стресс-тест (3000 случайных выражений,
 * численная сверка с BigInteger-вычислителем) — OK.
 *
 * ЧТО: вычислить выражение как полином от переменных (evalvars подставляются
 * числами evalints); вернуть список строк "коэффициент*var1*var2*..."
 * (переменные в терме по алфавиту), без нулевых коэффициентов; сортировка:
 * степень по убыванию, затем лексикографически по возрастанию.
 *
 * ПОЧЕМУ: полином = Map<канонический ключ из отсортированных переменных, Long>;
 * "" — свободный член. Одинаковые мономы складываются автоматически.
 * Рекурсивный спуск: expr = term (('+'|'-') term)*; term = factor ('*' factor)*;
 * factor = число | имя | '(' expr ')' | унарный знак. Умножение — декартово
 * произведение мономов, ключи сливаются двумя указателями (с повторами).
 *
 * МИНИ-ПРИМЕР 1: "(e + 8) * (e - 8)" → {"e*e":1, "e":0, "":-64} →
 *   ["1*e*e", "-64"].
 * МИНИ-ПРИМЕР 2: "e + 8 - a + 5", e=1 → 14 - a → ["-1*a", "14"].
 * Сложность: O(n*M*V) разбор/сложение, O(|A|*|B|*V) умножение; n<=250.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BasicCalculatorIV {

    /**
     * Полиномиальное вычисление выражения с рекурсивным спуском.
     */
    public List<String> basicCalculatorIV(String expression, String[] evalvars, int[] evalints) {
        Map<String, Long> values = new HashMap<>();
        for (int i = 0; i < evalvars.length; i++) values.put(evalvars[i], (long) evalints[i]);
        Map<String, Long> poly = new Parser(expression, values).parseExpression();

        List<Map.Entry<String, Long>> terms = new ArrayList<>();
        for (Map.Entry<String, Long> e : poly.entrySet()) {
            if (e.getValue() != 0) terms.add(e);
        }
        terms.sort((x, y) -> {
            int dx = degree(x.getKey()), dy = degree(y.getKey());
            if (dx != dy) return Integer.compare(dy, dx);
            return x.getKey().compareTo(y.getKey());
        });

        List<String> ans = new ArrayList<>();
        for (Map.Entry<String, Long> e : terms) {
            String key = e.getKey();
            ans.add(e.getValue() + (key.isEmpty() ? "" : "*" + key));
        }
        return ans;
    }

    private static int degree(String key) {
        if (key.isEmpty()) return 0;
        int d = 1;
        for (int i = 0; i < key.length(); i++) if (key.charAt(i) == '*') d++;
        return d;
    }

    private static Map<String, Long> constant(long v) {
        Map<String, Long> p = new HashMap<>();
        if (v != 0) p.put("", v);
        return p;
    }

    private static Map<String, Long> negate(Map<String, Long> p) {
        Map<String, Long> r = new HashMap<>();
        for (Map.Entry<String, Long> e : p.entrySet()) {
            if (e.getValue() != 0) r.put(e.getKey(), -e.getValue());
        }
        return r;
    }

    private static Map<String, Long> add(Map<String, Long> a, Map<String, Long> b) {
        Map<String, Long> r = new HashMap<>(a);
        for (Map.Entry<String, Long> e : b.entrySet()) {
            long v = r.getOrDefault(e.getKey(), 0L) + e.getValue();
            if (v == 0) r.remove(e.getKey());
            else r.put(e.getKey(), v);
        }
        return r;
    }

    private static Map<String, Long> multiply(Map<String, Long> a, Map<String, Long> b) {
        Map<String, Long> r = new HashMap<>();
        for (Map.Entry<String, Long> x : a.entrySet()) {
            if (x.getValue() == 0) continue;
            for (Map.Entry<String, Long> y : b.entrySet()) {
                if (y.getValue() == 0) continue;
                String key = mergeKeys(x.getKey(), y.getKey());
                long v = r.getOrDefault(key, 0L) + x.getValue() * y.getValue();
                if (v == 0) r.remove(key);
                else r.put(key, v);
            }
        }
        return r;
    }

    private static String mergeKeys(String k1, String k2) {
        if (k1.isEmpty()) return k2;
        if (k2.isEmpty()) return k1;
        String[] a = k1.split("\\*");
        String[] b = k2.split("\\*");
        int i = 0, j = 0;
        StringBuilder sb = new StringBuilder();
        while (i < a.length || j < b.length) {
            String token;
            if (j >= b.length || (i < a.length && a[i].compareTo(b[j]) <= 0)) token = a[i++];
            else token = b[j++];
            if (sb.length() > 0) sb.append('*');
            sb.append(token);
        }
        return sb.toString();
    }

    private static class Parser {
        private final String s;
        private final Map<String, Long> env;
        private int pos = 0;

        Parser(String s, Map<String, Long> env) {
            this.s = s;
            this.env = env;
        }

        private void skipSpaces() {
            while (pos < s.length() && Character.isWhitespace(s.charAt(pos))) pos++;
        }

        Map<String, Long> parseExpression() {
            Map<String, Long> res = parseTerm();
            while (true) {
                skipSpaces();
                if (pos >= s.length()) break;
                char c = s.charAt(pos);
                if (c == '+') {
                    pos++;
                    res = add(res, parseTerm());
                } else if (c == '-') {
                    pos++;
                    res = add(res, negate(parseTerm()));
                } else break;
            }
            return res;
        }

        Map<String, Long> parseTerm() {
            Map<String, Long> res = parseFactor();
            while (true) {
                skipSpaces();
                if (pos < s.length() && s.charAt(pos) == '*') {
                    pos++;
                    res = multiply(res, parseFactor());
                } else break;
            }
            return res;
        }

        Map<String, Long> parseFactor() {
            skipSpaces();
            char c = s.charAt(pos);
            if (c == '+' || c == '-') {
                pos++;
                Map<String, Long> f = parseFactor();
                return c == '-' ? negate(f) : f;
            }
            if (c == '(') {
                pos++;
                Map<String, Long> inside = parseExpression();
                skipSpaces();
                if (pos < s.length() && s.charAt(pos) == ')') pos++;
                return inside;
            }
            if (c >= '0' && c <= '9') {
                long num = 0;
                while (pos < s.length() && s.charAt(pos) >= '0' && s.charAt(pos) <= '9') {
                    num = num * 10 + (s.charAt(pos) - '0');
                    pos++;
                }
                return constant(num);
            }
            int start = pos;
            while (pos < s.length() && s.charAt(pos) >= 'a' && s.charAt(pos) <= 'z') pos++;
            String name = s.substring(start, pos);
            if (env.containsKey(name)) return constant(env.get(name));
            Map<String, Long> p = new HashMap<>();
            p.put(name, 1L);
            return p;
        }
    }
}
