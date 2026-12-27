/*
 * Alternative solution by qwen4-multilingual (LeetCode 218. the-skyline-problem).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d770cb55cffe64FSljkDOFAbMG (LC218 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 218 «Проблема небоскрёбов»: по зданиям [left, right, height]
    // вернуть ключевые точки силуэта [x, h] — места, где высота меняется.
    //
    // Идея (sweep line + max-heap): каждое здание = 2 события по x:
    // начало (v = -h) и конец (v = +h). Сортируем события по (x, v):
    // при равных x отрицательные (начала) идут раньше положительных (концы),
    // поэтому соседние здания «срастаются» без ложного провала высоты.
    // Двигаемся слева направо: толкаем начала в кучу, концы — уменьшаем счётчик;
    // вершина кучи — текущая высота силуэта. Сменилась — фиксируем ключевую точку.
    //
    // Сложность: время O(n log n) (сортировка + k операций с кучей O(log n)),
    // память O(n).
    public List<List<Integer>> getSkyline(int[][] buildings) {
        int m = buildings.length;
        int[][] events = new int[2 * m][2];
        for (int i = 0; i < m; i++) {
            events[2 * i][0] = buildings[i][0];
            events[2 * i][1] = -buildings[i][2];    // начало здания: -h
            events[2 * i + 1][0] = buildings[i][1];
            events[2 * i + 1][1] = buildings[i][2]; // конец здания: +h
        }
        Arrays.sort(events, (a, b) ->
                a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));

        PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.reverseOrder()); // max-heap высот
        Map<Integer, Integer> cnt = new HashMap<>(); // сколько активных зданий каждой высоты
        List<List<Integer>> res = new ArrayList<>();
        int cur = 0; // текущая высота силуэта
        for (int[] e : events) {
            int x = e[0], v = e[1];
            if (v < 0) {                              // начало здания высоты -v
                cnt.merge(-v, 1, Integer::sum);
                heap.offer(-v);
            } else {                                  // конец здания высоты v
                cnt.merge(v, -1, Integer::sum);
            }
            // Ленивое удаление: вершина могла «протухнуть» (счётчик стал 0).
            while (!heap.isEmpty() && cnt.getOrDefault(heap.peek(), 0) == 0) heap.poll();
            int top = heap.isEmpty() ? 0 : heap.peek();
            if (top != cur) {                         // высота изменилась — ключевая точка
                res.add(Arrays.asList(x, top));
                cur = top;
            }
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Резюме (по-русски):
 * - Классический sweep-line: события (x, ±h), куча высот с ленивым удалением и счётчиками — стандартный приём для этой задачи, без подглядываний.
 * - Сложность O(n log n) по времени, O(n) по памяти; сортировка по (x, v) гарантирует, что при равных x сначала поднимаются, потом опускаются.
 * - Нюанс: в примере 1 есть точка [24,0] — финальное падение в 0 является ключевой точкой; поэтому для [[0,2,3],[2,5,3]] корректный полный ответ [[0,3],[5,0]], а не [[0,3]].
 * - Также в примере 1 при x=2 высота 9 (не 10): [[2,9],[3,15],[7,12],[12,0],[15,10],[20,8],[24,0]].
 */
