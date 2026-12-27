/**
 * LeetCode 630 — Course Schedule III (Hard).
 * https://leetcode.com/problems/course-schedule-iii/
 * Accepted (Java). Arbiter: выбран A (qwen4) — первым завершил;
 * brute-force 2000 случайных кейсов (n<=10, bitmask + EDF) — 0 расхождений.
 *
 * ЧТО: курсы [duration, lastDay]; идём с t=0; успеть закончить до дедлайна;
 * максимум курсов.
 *
 * ПОЧЕМУ: сортировка по дедлайну (EDF) + жадность с max-heap: берём всё;
 * если time > lastDay — выбрасываем самый длинный курс (обменный аргумент:
 * замена длинного на короткий не ухудшает дедлайны и оставляет число курсов).
 *
 * КАК: sort по lastDay; time += dur; offer(dur); if (time > last) time -= poll();
 * ответ = size. O(n log n), память O(n).
 *
 * МИНИ-ПРИМЕР [[100,200],[200,1300],[1000,1250],[2000,3200]]:
 *   (100,200) time=100; (200,1300) time=300; (1000,1250) time=1300>1250 →
 *   выкинуть 1000 → time=300; (2000,3200) time=2300 → размер 3.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class CourseScheduleIII {

    /**
     * Задача: максимум курсов, успевших до дедлайнов (жадность + max-heap).
     */
    public int scheduleCourse(int[][] courses) {
        Arrays.sort(courses, (a, b) -> a[1] != b[1] ? a[1] - b[1] : a[0] - b[0]);
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int time = 0;
        for (int[] c : courses) {
            time += c[0];
            maxHeap.offer(c[0]);
            if (time > c[1]) {
                time -= maxHeap.poll();
            }
        }
        return maxHeap.size();
    }
}
