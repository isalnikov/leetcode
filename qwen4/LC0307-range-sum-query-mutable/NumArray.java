/*
 * Alternative solution by qwen4-multilingual (LeetCode 307. range-sum-query-mutable).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d575caabbffeYnW8lpzfm5s0ED (LC307 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class NumArray {
    // Задача 307: массив int[] с двумя операциями:
    //  - update(index, val): nums[index] = val
    //  - sumRange(left, right): сумма nums[left..right] включительно
    //
    // Идея (дерево Фенвика / BIT): массив tree[], где tree[i] хранит сумму
    // элементов диапазона длины (i & -i), заканчивающегося позицией i.
    // Позволяет за O(log n) считать префикс и за O(log n) обновить элемент,
    // пробрасывая дельту вверх по индексам i += i & -i.
    private final int[] tree; // дерево размера n+1 (1-based)
    private final int[] nums; // текущие значения массива
    private final int n;

    public NumArray(int[] nums) {
        this.nums = nums;
        this.n = nums.length;
        this.tree = new int[n + 1];
        // Построение за O(n): каждый элемент tree[i] "доливает" себя
        // родителю tree[i + (i & -i)]
        for (int i = 1; i <= n; i++) {
            tree[i] += nums[i - 1];
            int j = i + (i & -i);
            if (j <= n) {
                tree[j] += tree[i];
            }
        }
    }

    // Сумма первых i элементов (позиции 0..i-1), O(log n)
    private int prefix(int i) {
        int s = 0;
        while (i > 0) {
            s += tree[i];
            i -= i & -i; // переход к родителю
        }
        return s;
    }

    public void update(int index, int val) {
        int delta = val - nums[index];
        nums[index] = val;
        // Пробрасываем дельту вверх по дереву, O(log n)
        for (int i = index + 1; i <= n; i += i & -i) {
            tree[i] += delta;
        }
    }

    public int sumRange(int left, int right) {
        // Сумма [left..right] = префикс(right+1) - префикс(left), O(log n)
        return prefix(right + 1) - prefix(left);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (по-русски):**
 * - Использовано дерево Фенвика (BIT) — классическая техника для префиксных сумм с точечными обновлениями.
 * - `sumRange(left, right)` считается как `prefix(right+1) - prefix(left)`; каждая операция — O(log n).
 * - Построение дерева за O(n) классическим «внутренним» способом (i + (i & -i)).
 * - Ничего не подглядывал — стандартное известное решение; при n ≤ 3·10⁴ и ≤5·10⁴ операций оно с большим запасом укладывается в лимиты.
 */
