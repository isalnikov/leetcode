/*
 * Alternative solution by qwen4-multilingual (LeetCode 224. basic-calculator).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76ff96cdffe2jfWU1FOcD35Qi (LC224 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 224 "Basic Calculator": вычислить выражение из '+', '-',
    // круглых скобок, пробелов и неотрицательных чисел (без * и /).
    //
    // Идея со стеком: при '(' кладём в стек текущий результат и текущий
    // знак, затем сбрасываем результат в 1 (вложенное выражение всегда
    // умножается/прибавляется через внешний знак) и знак в +1.
    // При ')' достаем сохранённые результат и знак и прибавляем
    // знак * результат. Знак (+1/-1) меняет действие следующего
    // числа; цифры накапливаем в result.
    //
    // Сложность: время O(n), память O(n) в худшем случае (вложенность скобок).
    public int calculate(String s) {
        java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();
        int result = 0;  // текущий накопленный результат
        int sign = 1;    // +1 или -1 — знак следующего числа
        int number = 0;
        boolean hasNumber = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                number = number * 10 + (c - '0');
                hasNumber = true;
            } else if (c == '+') {
                if (hasNumber) result += sign * number;
                number = 0;
                hasNumber = false;
                sign = 1;
            } else if (c == '-') {
                if (hasNumber) result += sign * number;
                number = 0;
                hasNumber = false;
                sign = -1;
            } else if (c == '(') {
                // сохраняем контекст внешнего выражения
                stack.push(result);
                stack.push(sign);
                result = 1; // внутренний результат умножится на внешний знак
                sign = 1;
            } else if (c == ')') {
                if (hasNumber) result += sign * number;
                number = 0;
                hasNumber = false;
                int outerSign = stack.pop();
                int outerResult = stack.pop();
                result = outerResult + outerSign * result;
                sign = 1;
            }
            // пробелы просто пропускаем
        }
        if (hasNumber) result += sign * number;
        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический стек-подход: при `(` пушим текущий результат и знак, сбрасываем `result=1`, `sign=+1`; при `)` извлекаем контекст и прибавляем `внешний_знак * результат`.
 * - Цифры накапливаются в число, `+`/`-` меняют знак; результат складывается по мере обработки операторов.
 * - Сложность: время O(n), память O(глубина вложенности скобок).
 * - Приём хорошо известный (стандартное решение задачи), без подглядываний — выведен из идея «контекст скобок в стеке».
 */
