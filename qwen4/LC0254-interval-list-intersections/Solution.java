/*
 * Alternative solution by qwen4-multilingual (LeetCode 254. interval-list-intersections).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76cab4edffecV56vkTAr0Iyxz (LC254 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        // Задача: вернуть пересечение двух отсортированных списков отрезков (LC 986).
        // Идея: два указателя. Отрезки [a1,b1] и [a2,b2] пересекаются, если
        // lo = max(a1,a2) <= hi = min(b1,b2); пересечение — [lo,hi].
        // После каждого шага продвигаем тот указатель, чей отрезок кончается раньше:
        // он уже не может дать новые пересечения (с текущим и последующими).
        List<int[]> res = new ArrayList<>();
        int i = 0, j = 0;
        while (i < firstList.length && j < secondList.length) {
            int lo = Math.max(firstList[i][0], secondList[j][0]);
            int hi = Math.min(firstList[i][1], secondList[j][1]);
            if (lo <= hi) {
                res.add(new int[]{lo, hi});
            }
            // Сдвигаем того, кто раньше закончит
            if (firstList[i][1] < secondList[j][1]) {
                i++;
            } else {
                j++;
            }
        }
        return res.toArray(new int[res.size()][]);
    }
    // Сложность: время O(m+n), память O(1) дополнительно (кроме результата).
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический двухуказательный обход двух отсортированных списков отрезков — стандартная техника для задачи о пересечении интервалов.
 * - Пересечение текущей пары: `[max(начал), min(концов)]`; если не пусто — добавляем в ответ.
 * - Продвигаем указатель с меньшим правым концом — он «отстаёт» и с текущим отрезком больше не пересечётся.
 * - Сложность: время O(m+n), дополнительная память O(1).
 * - Ничего не подглядывал — известная задача, решение сформулировано самостоятельно.
 */
