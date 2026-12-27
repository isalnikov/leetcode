/*
 * Alternative solution by qwen4-multilingual (LeetCode 384. shuffle-an-array).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56b2c15cffemTJmJBqkRpuKln (LC384 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// 384. Перемешивание массива (Средняя сложность).
// Конструктор сохраняет ОРИГИНАЛ; reset() возвращает копию оригинала;
// shuffle() возвращает НОВЫЙ массив — равномерно случайную перестановку.
//
// Идея Фишера-Йетса: идём справа налево; на шаге i выбираем j случайно
// из [0, i] и меняем a[i], a[j]. Каждое j независимо равновероятно,
// поэтому все n! перестановок получаются с вероятностью 1/n! — ровно равномерно.
class Solution {
    private final int[] original; // оригинал, не мутируется
    private final Random rnd = new Random();

    public Solution(int[] nums) {
        // Клонируем, чтобы внешний массив не ломал наш оригинал
        this.original = nums.clone();
    }

    // reset(): возвращаем копию оригинала (не сам массив — защита от мутаций)
    public int[] reset() {
        return original.clone();
    }

    // shuffle(): Fisher-Yates по убыванию: a[i] <- случайный элемент из a[0..i]
    // O(n) за вызов, O(n) память на копию
    public int[] shuffle() {
        int[] a = original.clone();
        for (int i = a.length - 1; i > 0; i--) {
            int j = rnd.nextInt(i + 1); // j в [0, i] включительно
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
        return a;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический алгоритм Фишера-Йетса (известная техника, без подглядываний): обратный проход с `rnd.nextInt(i+1)` и свопом — даёт ровно равномерное распределение всех n! перестановок.
 * - Оригинал хранится как `nums.clone()`; и `reset()`, и `shuffle()` возвращают копии, поэтому они не мутируют друг друга.
 * - Сложность: `shuffle()` — O(n) время, O(n) память; `reset()` — O(n) (копия).
 * - `Random rnd` создаётся один раз в конструкторе — быстрее, чем на каждый вызов.
 */
