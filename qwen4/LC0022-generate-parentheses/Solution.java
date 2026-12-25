/*
 * Alternative solution by qwen4-multilingual (LeetCode 22. generate-parentheses).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a958692ffektxq8L5jI6M5ax (LC22 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 22 (LeetCode): сгенерировать все корректные комбинации
// из n пар круглых скобок, например n=3 -> ["((()))","(()())","(())()",...].
class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        backtrack(res, sb, 0, 0, n);
        return res;
    }

    // Идея бэктрекинга: строим скобки по одной.
    // '(' можно добавить, если открытых ещё меньше n;
    // ')' — только если закрытых меньше, чем открытых (иначе некорректно).
    // Когда длина строки достигла 2n — записали готовый вариант.
    private void backtrack(List<String> res, StringBuilder sb, int open, int close, int n) {
        if (sb.length() == 2 * n) {
            res.add(sb.toString());
            return;
        }
        if (open < n) {
            sb.append('(');
            backtrack(res, sb, open + 1, close, n);
            sb.deleteCharAt(sb.length() - 1); // откат (backtrack)
        }
        if (close < open) {
            sb.append(')');
            backtrack(res, sb, open, close + 1, n);
            sb.deleteCharAt(sb.length() - 1); // откат (backtrack)
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классический бэктрекинг с `StringBuilder` и откатом — `'('` добавляем при `open < n`, `')'` при `close < open`; это само по себе гарантирует корректность, без последующей фильтрации.
 * - Сложность: время ~O(4ⁿ/√n) (число Каталана Cn × длина строки), память O(n) на стек рекурсии без выхода.
 * - Это стандартная известная техника для задачи 22, ничего не подглядывал — типовой шаблон бэктрекинга.
 */
