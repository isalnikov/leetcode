/*
 * Alternative solution by qwen4-multilingual (LeetCode 283. move-zeroes).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d578eae12ffekMT7GefdIe0rLU (LC283 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 283: "Move Zeroes" — переместить все нули в конец массива,
// сохранив относительный порядок ненулевых элементов. In-place, без копии.
//
// Идея двух указателей:
//   slow — позиция, куда встанет следующий ненулевой элемент
//          (все элементы до slow включительно — уже «упорядоченные» ненулевые).
//   fast — сканирующий указатель; если nums[fast] != 0, меняем его местами
//          с nums[slow] и продвигаем slow.
//   Когда nums[fast] == 0 — просто пропускаем; в конце всё, что правее slow,
//   — нули.
//
// Сложность: время O(n) — один проход; память O(1) — только два индекса.
class Solution {
    public void moveZeroes(int[] nums) {
        int slow = 0; // граница «упорядоченной» части
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != 0) {
                // swap: ставим ненулевой элемент на границу
                int tmp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast] = tmp;
                slow++;
            }
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Классический двухуказательный приём: `fast` сканирует, `slow` указывает границу ненулевых.
 * - Каждый ненулевой элемент «переезжает» на место `slow` и вперёд, нули автоматически оказывается справа.
 * - Время O(n), память O(1), инкрементально и in-place.
 * - Техника известная (двух указателей), без подглядываний — стандартный паттерн для этой задачи.
 */
