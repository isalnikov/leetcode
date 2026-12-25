/*
 * Alternative solution by qwen4-multilingual (LeetCode 42. trapping-rain-water).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a6e8962ffeTAdsv7j7U4VD1D (LC42 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 42: "Ловушка для дождевой воды" (Trapping Rain Water).
    // Дан массив высот столбцов (ширина каждого = 1). Найти, сколько воды
    // удержится между столбцами после дождя.
    //
    // Идея (two pointers + leftMax/rightMax):
    // Вода над столбцом i = min(leftMax, rightMax) - height[i],
    // где leftMax — макс. высота слева от i, rightMax — справа.
    // Двигая два указателя к центру, поддерживаем текущие leftMax и rightMax.
    // Ключевой инсайт: если height[left] < height[right], то для левой стороны
    // достаточно знать leftMax — справа гарантированно есть столбец выше,
    // поэтому точное значение rightMax не важно, и наоборот.
    public int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int water = 0;
        while (left < right) {
            if (height[left] < height[right]) {
                // Слева меньше: обновляем левый максимум или копим воду
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    water += leftMax - height[left];
                }
                left++;
            } else {
                // Справа меньше (или равно): симметрично для правого указателя
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    water += rightMax - height[right];
                }
                right--;
            }
        }
        return water;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: два указателя с поддержанием `leftMax`/`rightMax`; если меньший столбец слева — его вклад в воду определяется только `leftMax`.
 * - Сложность: время O(n), память O(1) — оптимально для этой задачи.
 * - Это классический известный приём (two pointers), не подглядывал — стандартное решение.
 * - Примеры: `[0,1,0,2,1,0,1,3,2,1,2,1]` → 6, `[4,2,0,3,2,5]` → 9. ✓
 */
