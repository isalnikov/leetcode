/*
 * Alternative solution by qwen4-multilingual (LeetCode 223. rectangle-area).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77014fe6ffeU5V5NsmPEK1L3T (LC223 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 223 "Rectangle Area": площадь объединения двух
    // осевых прямоугольников (внизу-слева, вверху-справа).
    //
    // Идея: площадь объединения = площадьA + площадьB − площадь пересечения.
    // Пересечение — прямоугольник по максимальным нижним левым координатам
    // и минимальным верхним правым; если min(прав.край) < max(лев.край)
    // (или то же по Y), пересечения нет, тогда вычитаем 0.
    //
    // Сложность: O(1) время, O(1) память.
    public int computeArea(int ax1, int ay1, int ax2, int ay2, int bx1, int by1, int bx2, int by2) {
        long areaA = (long) (ax2 - ax1) * (ay2 - ay1);
        long areaB = (long) (bx2 - bx1) * (by2 - by1);

        // Ширина и высота пересечения; отрицательные -> 0 (нет пересечения).
        long width = Math.min(ax2, bx2) - Math.max(ax1, bx1);
        long height = Math.min(ay2, by2) - Math.max(ay1, by1);
        long overlap = Math.max(0, width) * Math.max(0, height);

        // Сумма площадей до 4*10^10 не влезает в int, но ответ по условию
        // не превышает диапазон int; считаем в long и приводим в конце.
        return (int) (areaA + areaB - overlap);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический подход: площадь объединения = сумма площадей минус площадь пересечения.
 * - Пересечение через `max` нижних / `min` верхних координат, отрицательные размеры обнуляются.
 * - Промежуточные суммы считаются в `long`, чтобы не переполниться (до ~4·10¹⁰), результат — в `int`.
 * - Сложность O(1) по времени и памяти; приём стандартный, ничего не подглядывал.
 */
