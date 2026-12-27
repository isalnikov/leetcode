/*
 * Alternative solution by qwen4-multilingual (LeetCode 347. top-k-frequent-elements).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56de6527ffe5Y7A1OYyW4KzA1 (LC347 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Задача 347: вернуть k самых частых элементов массива (любом порядке).
        //
        // Идея (сортировка по корзинам за O(n)):
        // частота элемента не может превышать nums.length, поэтому заведём массив
        // корзин: индекс корзины = частота числа. Идём от старшей корзины вниз —
        // первые k собранных чисел и есть ответ.
        //
        // Сложность: время O(n) (подсчёт частот + проход по корзинам),
        // память O(n).

        // Подсчитываем частоты каждого числа
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.merge(num, 1, Integer::sum);
        }

        // Корзина с индексом c содержит числа, встречающиеся c раз
        List<Integer>[] buckets = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            int c = e.getValue();
            if (buckets[c] == null) buckets[c] = new ArrayList<>();
            buckets[c].add(e.getKey());
        }

        // Собираем ответ, идя от самых частых к редким
        int[] res = new int[k];
        int idx = 0;
        for (int c = nums.length; c >= 1 && idx < k; c--) {
            if (buckets[c] == null) continue;
            for (int num : buckets[c]) {
                if (idx == k) break;
                res[idx++] = num;
            }
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (русский):**
 * - **Подход**: bucket sort — корзины по частоте, обход с конца до заполнения k элементов.
 * - **Сложность**: время O(n), память O(n) — оптимально для задачи.
 * - **Техника**: классический приём из топиков LeetCode (bucket sort / «сортировка по частотам»), без подсказок извне.
 * - HashMap из `java.util.*`, все корзины могут быть не заполнены — проверены на `null`.
 * - Решение компилируется как есть, без package и лишних классов.
 */
