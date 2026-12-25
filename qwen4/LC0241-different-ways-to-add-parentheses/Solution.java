/*
 * Alternative solution by qwen4-multilingual (LeetCode 241. different-ways-to-add-parentheses).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76dd89e2ffeqT9L16o17xt8sx (LC241 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача: расставить скобки всеми возможными способами в выражении из
    // цифр и операторов +,-,* и вернуть все возможные результаты.
    //
    // Идея (разделяй и властвуй + мемоизация):
    // Для каждой позиции оператора i режем выражение на левую и правую часть,
    // рекурсивно считаем все их результаты и комбинируем каждой парой
    // через оператор. Ключевой приём — мемоизация в HashMap: подвыражения
    // часто повторяются (например, при разных скобочных раскладках одна и
    // та же часть выражения вычисляется снова), мемоизация убирает
    // экспоненциальные повторные вычисления.
    //
    // Сложность: число разных подвыражений ~O(n^2), каждое хранит до
    // O(n * Catalan(n-1)) результатов, поэтому в худшем случае
    // O(n^2 * Catalan(n)) времени/памяти (Catalan(n) — число
    // расстановок скобок); на практике с мемоизацией заметно быстрее
    // чистого рекурсивного перебора.
    private final Map<String, List<Integer>> memo = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> cached = memo.get(expression);
        if (cached != null) return cached;

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < expression.length(); i++) {
            char op = expression.charAt(i);
            if (op == '+' || op == '-' || op == '*') {
                List<Integer> left = diffWaysToCompute(expression.substring(0, i));
                List<Integer> right = diffWaysToCompute(expression.substring(i + 1));
                for (int a : left) {
                    for (int b : right) {
                        switch (op) {
                            case '+': result.add(a + b); break;
                            case '-': result.add(a - b); break;
                            case '*': result.add(a * b); break;
                        }
                    }
                }
            }
        }
        // Если операторов нет — выражение это число, возвращаем его.
        if (result.isEmpty()) {
            result.add(Integer.parseInt(expression));
        }
        memo.put(expression, result);
        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классическое «разделяй и властвуй»: режем выражение по каждому оператору, рекурсивно считаем лево/право, комбинируем все пары. Memoизация через `HashMap<String, List<Integer>>` убирает повторные вычисления одинаковых подвыражений. Сложность в худшем случае ~O(n²·Catalan(n)), на входе n ≤ 20 — работает быстро. Техника известная (стандартная задача на D&C + мемоизация), без подглядываний в решения.
 */
