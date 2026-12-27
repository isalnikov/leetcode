/*
 * Alternative solution by qwen4-multilingual (LeetCode 119. pascals-triangle-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d785e3e0affeeRW78744WFbAMq (LC119 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 119: «Треугольник Паскаля II» — вернуть rowIndex-ную строку (0-индексация).
// rowIndex=3 -> [1,3,3,1], 0 -> [1], 1 -> [1,1]. 0 <= rowIndex <= 33.
class Solution {
    public List<Integer> getRow(int rowIndex) {
        // Идея O(n)-памяти: храним только одну строку и обновляем её на месте.
        // Каждая строка — сумма двух соседних элементов предыдущей:
        // C(i, j) = C(i-1, j-1) + C(i-1, j).
        // Проходим справа налево (j от i-1 вниз), чтобы при чтении row[j-1]
        // он ещё не был перезаписан текущей итерацией — классический приём
        // одномерной «рюкзаковой» оптимизации (как в подходе к сумме подмножеств).
        int[] row = new int[rowIndex + 1];
        row[0] = 1; // C(i, 0) = 1 для любой строки
        for (int i = 1; i <= rowIndex; i++) {
            for (int j = i; j >= 1; j--) {
                row[j] += row[j - 1];
            }
        }
        // Сложность: время O(rowIndex^2), память O(rowIndex) (только сам результат).
        // При rowIndex <= 33 максимум C(33,16) = 1166803110 < 2^31 — влезает в int.
        List<Integer> result = new ArrayList<>(rowIndex + 1);
        for (int v : row) result.add(v);
        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический приём одномерного треугольника: одна строка, обновление справа налево (`row[j] += row[j-1]`), чтобы не затирать ещё нужные значения.
 * - Сложность: время O(rowIndex²), память O(rowIndex) — только результат.
 * - Проверка границ: rowIndex=33 → C(33,16) укладывается в int, переполнения нет.
 * - Известная техника (стандартное решение LeetCode 119), без подглядываний — вывел по рекурренте C(i,j) = C(i-1,j-1) + C(i-1,j).
 */
