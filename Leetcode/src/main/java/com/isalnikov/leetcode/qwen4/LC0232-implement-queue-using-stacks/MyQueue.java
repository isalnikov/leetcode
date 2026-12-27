/*
 * Alternative solution by qwen4-multilingual (LeetCode 232. implement-queue-using-stacks).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76f02b00ffe1syW2cHsiyVw4C (LC232 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// LeetCode 232: Implement Queue using Stacks (очередь FIFO через два стека)
//
// Идея: два стека — in (приём) и out (выдача).
// push всегда кладёт в in. When out пуст, переливаем весь in в out:
// порядок переворачивается, и вершина out становитсяHead очереди.
// Ключевой инсайт: каждый элемент переливается не более одного раза,
// поэтому амортизированная стоимость pop/peek — O(1).
class MyQueue {
    private Deque<Integer> in;  // стек приёма
    private Deque<Integer> out; // стек выдачи

    public MyQueue() {
        in = new ArrayDeque<>();
        out = new ArrayDeque<>();
    }

    public void push(int x) {
        in.push(x); // всегда толкаем в приёмный стек
    }

    // Перелив in -> out, только когда out пуст (амортизированно O(1))
    private void transfer() {
        if (out.isEmpty()) {
            while (!in.isEmpty()) {
                out.push(in.pop());
            }
        }
    }

    public int pop() {
        transfer();
        return out.pop();
    }

    public int peek() {
        transfer();
        return out.peek();
    }

    public boolean empty() {
        return in.isEmpty() && out.isEmpty();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Классический приём «два стека» (known technique, не подглядывал — стандартное решение задачи 232).
 * - push → в стек `in`; при pop/peek, если `out` пуст, переливаем всё `in` в `out` (переворот порядка = FIFO).
 * - Сложность: push O(1), pop/peek/empty — амортизированно O(1), худший случай O(n), но каждый элемент переливается ровно один раз.
 * - Память O(n). Использован `ArrayDeque` как стек — быстрее `Stack`.
 */
