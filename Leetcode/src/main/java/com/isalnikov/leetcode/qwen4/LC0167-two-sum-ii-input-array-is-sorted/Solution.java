/*
 * Alternative solution by qwen4-multilingual (LeetCode 167. two-sum-ii-input-array-is-sorted).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77a926f9ffe1sq2RwDv5cE7Ow (LC167 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        // Задача: в отсортированном массиве найти два числа, дающих в сумме target,
        // вернуть их 1-индексированные индексы (index1 < index2).
        //
        // Идея: два указателя (two pointers). lo слева, hi справа.
        // - Если сумма слишком мала — сдвигаем lo вправо (увеличиваем сумму).
        // - Если сумма слишком велика — сдвигаем hi влево (уменьшаем сумму).
        // - Ключевой инсайт: так как массив отсортирован, каждый шаг отбрасывает
        //   минимум один кандидат, и решение гарантированно находится.
        //
        // Сложность: время O(n), память O(1).
        int lo = 0, hi = numbers.length - 1;
        while (lo < hi) {
            int sum = numbers[lo] + numbers[hi];
            if (sum == target) return new int[]{lo + 1, hi + 1};
            if (sum < target) lo++;
            else hi--;
        }
        return new int[]{-1, -1}; // по условию решение единственно, сюда не доходим
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический two pointers — указатели с двух концов отсортированного массива, при сумме < target сдвигаем левый, при сумме > target — правый.
 * Сложность: время O(n), дополнительная память O(1) — оптимально для отсортированного входа.
 * Это известная стандартная техника для задачи 167, без подглядываний; хэш-таблица здесь не нужна, так как сортировка уже гарантирует монотонность.
 */
