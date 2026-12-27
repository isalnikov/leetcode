/*
 * Alternative solution by qwen4-multilingual (LeetCode 155. min-stack).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d780f04feffeNDTw1P6fsxlQAm (LC155 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// LeetCode 155. Min Stack
// Задача: спейс с методами push, pop, top, getMin — все за O(1).
//
// Идея (две стопки): основная стопка хранит значения; вспомогательная
// (минимальная) стопка хранит минимумы — при каждом push кладём
// min(val, текущий минимум). Так верх мин-стопки — всегда текущий минимум,
// и после pop обеих стопок минимум корректно «откатывается».
//
// Сложность: каждая операция — O(1) по времени, O(n) по памяти.

import java.util.*;

class MinStack {
    private Deque<Integer> stack; // основная стопка
    private Deque<Integer> minStack; // стопка текущих минимумов

    public MinStack() {
        stack = new ArrayDeque<>();
        minStack = new ArrayDeque<>();
        minStack.push(Integer.MAX_VALUE); // «нейтральный» минимум-заглушка
    }

    public void push(int val) {
        stack.push(val);
        // кладём минимум из текущего значения и вершины мин-стопки
        minStack.push(Math.min(val, minStack.peek()));
    }

    public void pop() {
        // выталкиваем из обеих стопок — минимумы синхронно «откатываются»
        stack.pop();
        minStack.pop();
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический приём «две стопки»: основная + вспомогательная с префиксными минимумами.
 * - Каждая операция — O(1) по времени, O(n) по памяти.
 * - Заглушка `Integer.MAX_VALUE` убирает проверки на пустую мин-стопку.
 * - Это известное эталонное решение задачи (стандартная техника для LeetCode 155), без подглядываний — приём из классики.
 */
