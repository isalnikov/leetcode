/*
 * Alternative solution by qwen4-multilingual (LeetCode 11. container-with-most-water).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7aa131e8ffejYX04JX6hhyOdx (LC11 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int maxArea(int[] height) {
        // Задача: Container With Most Water (LeetCode 11).
        // Найти две вертикали, вместе с осью X образующие контейнер
        // с максимальной площадью: (j - i) * min(height[i], height[j]).
        //
        // Идея двух указателей: стартуем с самого широкого контейнера
        // (края массива). Площадь ограничена меньшей из сторон.
        // Если передвинуть указатель большей стороны внутрь, ширина
        // уменьшится, а высота не может вырасти больше текущей меньшей
        // стороны — значит лучший контейнер с этой стороной уже найден.
        // Поэтому каждый шаг двигаем ВНУТРЬ указатель со СМЕНЬШЕЙ
        // высотой: только так можно получить большую площадь.
        //
        // Сложность: время O(n), память O(1).
        int left = 0, right = height.length - 1;
        int best = 0;
        while (left < right) {
            int area = (right - left) * Math.min(height[left], height[right]);
            if (area > best) best = area;
            if (height[left] < height[right]) left++;
            else right--;
        }
        return best;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический двух указателей с двух концов массива, сдвигаем указатель у меньшей вертикали.
 * Ключевая инсайция: при уменьшении ширины площадь может вырасти только если высота другой стороны увеличится, поэтому худшую сторону выгоднее двигать.
 * Сложность: время O(n), память O(1) — оптимално для этой задачи.
 * Это известная стандартная техника (two pointers), без подглядываний.
 */
