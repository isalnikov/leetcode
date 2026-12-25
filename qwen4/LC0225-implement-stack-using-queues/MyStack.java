/*
 * Alternative solution by qwen4-multilingual (LeetCode 225. implement-stack-using-queues).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76fcf315ffeYghBgqxvTyw5UC (LC225 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 225: Реализовать стек (LIFO), используя только очереди (FIFO).
// Идея: храним одну очередь. При push(x) кладем x в хвост,
// затем поворачиваем очередь: переносим первые (size-1) элементов в конец,
// так новый элемент x оказывается в начале — его и забираем при pop/top.
class MyStack {
    private final Queue<Integer> queue = new LinkedList<>();

    public MyStack() {
    }

    // push(x): добавляем в хвост, потом поворот очереди (O(n))
    public void push(int x) {
        queue.offer(x);
        int n = queue.size();
        // поворачиваем: все старые элементы уходят за x — он становится первым
        for (int i = 1; i < n; i++) {
            queue.offer(queue.poll());
        }
    }

    // pop(): верхушка — всегда голова очереди, O(1)
    public int pop() {
        return queue.poll();
    }

    // top(): смотрим голову без удаления, O(1)
    public int top() {
        return queue.peek();
    }

    public boolean empty() {
        return queue.isEmpty();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: одна очередь; при push элемент добавляется в хвост, затем очередь поворачивается (перенос size−1 элементов в конец), чтобы новый элемент всегда лежал в начале.
 * - Сложность: push — O(n), pop/top/empty — O(1) (в среднем, по размеру очереди).
 * - Это известная техника «rotate to front» (стандартное решение LeetCode 225); подглядываний не было.
 */
