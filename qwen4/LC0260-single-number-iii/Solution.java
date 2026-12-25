/*
 * Alternative solution by qwen4-multilingual (LeetCode 260. single-number-iii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7679acb4ffe6436qZhBcxaFgS (LC260 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int[] singleNumber(int[] nums) {
        // Задача: в массиве ровно два элемента встречаются по одному разу,
        // остальные — ровно дважды. Найти эти два одиночки за O(n) и O(1) памяти.
        //
        // Идея: XOR всех элементов даёт x = a ^ b (пары взаимно уничтожаются).
        // Так как a != b, x != 0. Lowest set bit: diffBit = x & (-x) — это бит,
        // в котором a и b различаются. Разделяем массив по этому биту на две
        // группы: каждый «дубль» попадает целиком в одну группу (равные числа
        // имеют одинаковый бит), а a и b — в разные. XOR внутри каждой группы
        // оставляет ровно одного одиночку.

        int x = 0;
        for (int v : nums) {
            x ^= v;
        }
        int diffBit = x & (-x); // младший установленный бит

        int a = 0, b = 0;
        for (int v : nums) {
            if ((v & diffBit) != 0) {
                a ^= v; // одна группа
            } else {
                b ^= v; // другая группа
            }
        }
        // Сложность: время O(n), память O(1) — классический приём
        // XOR-разделения по минимальному различающему биту.
        return new int[]{a, b};
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (по-русски):**
 * - Подход: XOR всех элементов → `x = a^b`; через `x & (-x)` выделяем бит, различающий `a` и `b`; делим массив на две группы по этому биту и XOR-им каждую — получаем двух одиночек.
 * - Дубликеты всегда попадают в одну группу целиком, поэтому в каждой группе XOR «съедает» пары.
 * - Сложность: время O(n), дополнительная память O(1) — оптимально.
 * - Known technique: классический XOR-трюк с lowest set bit; ничего не подглядывал, решение стандартное.
 */
