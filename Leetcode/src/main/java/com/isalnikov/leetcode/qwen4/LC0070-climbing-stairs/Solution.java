/*
 * Alternative solution by qwen4-multilingual (LeetCode 70. climbing-stairs).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a2ca0fcffezpwWk6nizHdE5d (LC70 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int climbStairs(int n) {
        // Задача: подняться по n ступеням, за шаг 1 или 2 ступени.
        // Сколько разных способов достичь вершины?
        //
        // Идея (Фибоначчи): ways(n) = ways(n-1) + ways(n-2),
        // т.к. на последнюю ступень можно попасть из n-1 (шаг 1)
        // или из n-2 (шаг 2). База: ways(1)=1, ways(2)=2.
        //
        // Сложность: время O(n), память O(1) — две скользящие переменные.
        int prev = 1; // ways(0) = 1 (пустой путь)
        int curr = 1; // ways(1) = 1
        for (int i = 2; i <= n; i++) {
            int next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классическая задача на динамику, сводящаяся к числам Фибоначчи: `ways(n) = ways(n-1) + ways(n-2)`.
 * - Использованы две скользящие переменные вместо массива — память O(1), время O(n).
 * - Это известная задача (LeetCode 70), приём стандартный, без подглядываний — базовый шаблон DP.
 * - При n ≤ 45 ответ умещается в `int` (45-е Фибоначчи ≈ 1.8 млрд < 2³¹−1).
 */
