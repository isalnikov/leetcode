/*
 * Alternative solution by qwen4-multilingual (LeetCode 150. evaluate-reverse-polish-notation).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d78184fc9ffeCMx5CYWoc4nJq3 (LC150 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 150: вычислить значение выражения в обратной польской записи (RPN).
// Токены — целые числа или операторы +, -, *, /; деление целочисленное,
// с усечением к нулю (что в Java и делает оператор /).
//
// Идея со стеком: идём слева направо; число — кладём в стек;
// оператор — снимаем два операнда (сначала правый b, потом левый a),
// применяем операцию и кладём результат обратно.
// В конце в стеке ровно один элемент — ответ.
class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String t : tokens) {
            switch (t) {
                case "+": case "-": case "*": case "/": {
                    int b = stack.pop(); // второй снятый — правый операнд
                    int a = stack.pop(); // первый снятый — левый операнд
                    switch (t) {
                        case "+": stack.push(a + b); break;
                        case "-": stack.push(a - b); break;
                        case "*": stack.push(a * b); break;
                        default:  stack.push(a / b); break; // усечение к нулю
                    }
                    break;
                }
                default:
                    stack.push(Integer.parseInt(t));
            }
        }
        return stack.pop();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический подход со стеком: числа кладём в стек, на оператор снимаем b, затем a, вычисляем и кладём результат; ответ — единственный элемент в конце. Сложность: время O(n), память O(n) (в худшем случае все токены — числа). Деление в Java уже усечается к нулю, поэтому переполнение по знаку и длинные арифметики не нужны. Это стандартная известная техника, без подглядываний.
 */
