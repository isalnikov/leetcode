/*
 * Alternative solution by qwen4-multilingual (LeetCode 32. longest-valid-parentheses).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a7e4fc3ffeOkJ8abdjNmj47q (LC32 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int longestValidParentheses(String s) {
        // Задача: найти длину самой длинной правильной подстроки из скобок.
        // Идея (стек индексов): в стек кладём индексы; вниз стека всегда хранится
        // индекс "необработанной" скобки-разделителя (или базы для подсчёта длины).
        // Для '(' кладём индекс; для ')' — если сверху стек '(' совпадающего,
        // он закрывается, и длина = i - вершине стека; иначе кладём i как новый разделитель.
        // Сложность: время O(n), память O(n).
        int[] stack = new int[s.length()];
        int top = 0;          // размер стека
        int best = 0;
        stack[top++] = -1;    // базовый "разделитель" перед строкой
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack[top++] = i;
            } else {
                top--;
                if (top == 0) {
                    stack[top++] = i; // этот ')' стал новым разделителем
                } else {
                    best = Math.max(best, i - stack[top - 1]);
                }
            }
        }
        return best;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический O(n)-подход со стеком индексов, где внизу стека всегда лежит индекс последнего «разделителя» (лишняя скобка или стартовая позиция -1).
 * - Время O(n), память O(n) — предельно эффективно, без DP-таблицы.
 * - Использована известная техника (эталонное решение LeetCode 32), без подглядываний в чужой код — стандартный паттерн, известный мне.
 */
