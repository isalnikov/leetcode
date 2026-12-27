/*
 * Alternative solution by qwen4-multilingual (LeetCode 201. bitwise-and-of-numbers-range).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7739e73affeAuHKS7UTMoR7S3 (LC201 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 201: побитовое И всех чисел диапазона [left, right].
    // Идея: при любом бите выше общего префикса внутри диапазона попазятся чётное
    // и нечётное (или просто и 0, и 1) значение, поэтому в результате остаются
    // только старшие общие биты left и right. Сдвигаем оба вправо, пока не станут
    // равны, считаем число сдвигов; ответ — общий префикс, сдвинутый обратно.
    // Сложность: время O(log n) (до 31 итерации), память O(1).
    // Классический приём "общий префикс" ( Brian Kernighan / prefix shift ).
    public int rangeBitwiseAnd(int left, int right) {
        int shifts = 0;
        while (left != right) {
            left >>= 1;
            right >>= 1;
            shifts++;
        }
        return left << shifts;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: сдвигаем `left` и `right` вправо, пока они не совпадут, считая сдвиги — все младшие биты обнуляются в И, остаётся общий префикс, который возвращаем сдвигом влево.
 * Сложность: O(log n) по времени (максимум 31 итерация), O(1) памяти.
 * Это известная стандартная техника (общий префикс границ), без подглядывания.
 */
