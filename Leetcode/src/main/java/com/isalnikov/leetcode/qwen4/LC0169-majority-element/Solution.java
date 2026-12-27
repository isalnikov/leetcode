/*
 * Alternative solution by qwen4-multilingual (LeetCode 169. majority-element).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77a09a08ffey5feQ4vgJh5IIQ (LC169 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 169: «Элемент, который встречается чаще, чем n/2 раз».
// Garanteed: мажоритарный элемент существует.
// Идея (алгоритм Бойера—Мура): так как элемент встречается более n/2 раз,
// при «взаимном уничтожении»PARных (разных) элементов он всегда выживет:
// каждый не-мажоритарный элемент может «убить» максимум (n/2 - 1) мажоритарных,
// этого не хватит, чтобы перебить все его вхождения.
// Алгоритм: идём с кандидатом и счётчиком; совпал — count++, иначе count--;
// когда count == 0 — кандидат = текущий элемент.
// Сложность: время O(n), память O(1).
class Solution {
    public int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;
        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Классический алгоритм Бойера—Мура (известная техника, без подглядываний).
 * - Один проход: кандидат + счётчик; совпадение — +1, иначе −1, при нуле — смена кандидата.
 * - Мажоритарный элемент встречается > n/2 раз, поэтому гарантированно переживает парное «уничтожение».
 * - Сложность: O(n) по времени, O(1) по памяти — оптимально для условия задачи.
 */
