/*
 * Alternative solution by qwen4-multilingual (LeetCode 57. insert-interval).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a4146a2ffeTGNcK1fjqA6aYp (LC57 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/**
 * LeetCode 57 — Insert Interval (Середина).
 *
 * Задача: дан отсортированный массив непересекающихся интервалов
 * и новый интервал. Вставить новый интервал так, чтобы результат
 * остался отсортированным и без пересечений (пересекающиеся
 * интервалы нужно объединить). Вернуть результат.
 *
 * Идея (три фазы, один проход):
 * 1) Все интервалы, которые полностью END перед новым,
 *    просто копируем в ответ — они не могут пересекаться.
 * 2) Пока интервалы ПЕРЕКРЫВАЮТ новый (или равны ему),
 *    расширяем границы нового: start = min(start, i.start),
 *    end = max(end, i.end).
 * 3) Оставшиеся интервалы (начинаются после конца нового)
 *    дописываем как есть.
 *
 * Ключевой момент: после фазы 2 новый интервал — это уже
 * объединение всех перекрывавших его отрезков, т.е.
 * границы финального слитого интервала.
 *
 * Сложность: по времени O(n) — один проход;
 * по памяти O(n) — выходной массив (без учёта вывода).
 */
class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> res = new ArrayList<>();
        int i = 0, n = intervals.length;

        // Фаза 1: интервалы целиком левее нового — копируем.
        while (i < n && intervals[i][1] < newInterval[0]) {
            res.add(intervals[i]);
            i++;
        }

        // Фаза 2: сливаем все перекрывающие интервалы в новый.
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        res.add(newInterval);

        // Фаза 3: интервалы целиком правее — дописываем.
        while (i < n) {
            res.add(intervals[i]);
            i++;
        }

        return res.toArray(new int[res.size()][]);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический однопроходный метод вставки в отсортированный массив интервалов — три фазы (копируем левее, сливаем перекрывающиеся, дописываем правее). Сложность: время O(n), память O(n). Это стандартная известная техника из лекций/книг по алгоритмам (аналогично обобщению слияния интервалов), без подглядывания в решения — задача из моего знания.
 */
