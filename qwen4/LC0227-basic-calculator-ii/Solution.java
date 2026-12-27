/*
 * Alternative solution by qwen4-multilingual (LeetCode 227. basic-calculator-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76f99742ffet8foDin4VYmmil (LC227 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 227: вычислить выражение из +, -, *, / без скобок.
    // Идея приоритетов: * и / выполняются на месте — держим prev (последний
    // операнд) и pending-операцию; при *// сразу применяем prev к текущему
    // числу и обновляем prev; при +/- кладём prev в стек и запоминаем новую
    // операцию. В конце — сумма стека. O(n) время, O(n) память.
    public int calculate(String s) {
        java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();
        int prev = 0;           // последний операнд, ещё не "закрытый" операцией
        char op = '+';          // операция, применённая к prev
        int num = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                num = num * 10 + (c - '0');
            }
            if ((c < '0' || c > '9') && c != ' ' || i == s.length() - 1) {
                // дошли до оператора (или конца) — закрываем операнд num
                if (op == '+') {
                    stack.push(prev);
                    prev = num;
                } else if (op == '-') {
                    stack.push(-prev);
                    prev = num;
                } else if (op == '*') {
                    prev = prev * num; // * применяется немедленно
                } else { // '/'
                    prev = prev / num; // деление с отбрасыванием к нулю (Java по умолчанию)
                }
                op = c;
                num = 0;
            }
        }
        int sum = 0;
        while (!stack.isEmpty()) {
            sum += stack.pop();
        }
        return sum + prev;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический приём «стек + prev-термин» — операнды с +/− копятся со знаком в стеке, а * // применяются к prev сразу, что даёт приоритет без явных скобок.
 * Сложность: время O(n), память O(n) (можно reduzировать до O(1), если хранить только последнюю слагаемую вместо стека — тогда ещё быстрее).
 * Техника известная (стандартная для LeetCode 227), без подглядывания к коду — реализация своя.
 * Деление в Java уже отсекает к нулю, что соответствует условию.
 */
