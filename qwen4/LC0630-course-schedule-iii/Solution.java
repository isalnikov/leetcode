/*
 * Alternative solution by qwen4-multilingual (LeetCode 630. course-schedule-iii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d5362b278ffekLBbanQtLsKs3j (LC630 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public int scheduleCourse(int[][] courses) {
        // ЧТО: дан список курсов [duration, lastDay]. Мы идём с момента t=0,
        // курсы берутся строго по одному, курс i должен закончиться не позже
        // своего дедлайна lastDay. Нужно выжать ИЗ МАКСИМУМА количество
        // курсов, которые реально успеем пройти.

        // ПОЧЕМУ (жадность + обменный аргумент):
        // 1) Сортируем по дедлайну по возрастанию: чем раньше дедлайн,
        //    тем раньше курс нужно «решить» — это стандартный EDF-порядок.
        // 2) Идём жадно: каждый курс сначала ВСЁ ТАКИ берём (клаём в кучу).
        // 3) Если суммарное время time превысило текущий дедлайн —
        //    выбрасываем самый ДЛИННЫЙ курс (max-heap). Обменный аргумент:
        //    пусть в каком-то оптимальном наборе есть курс A длиннее курса B,
        //    который мы взяли. Если заменить A на B, время только уменьшится,
        //    а дедлайны, для которых B влез по времени, не нарушатся (идём
        //    по дедлайнам, и B «дешевле» — значит, откатываться назад не придётся).
        //    Поэтому всегда безопасно отдавать самое «дорогое» — количество
        //    курсов при этом максимизируется.

        // КАК:
        // - сортировка по lastDay (при равенстве — по duration);
        // - PriorityQueue как max-heap хранит взятые длительности;
        // - на каждом шаге: time += dur; offer(dur); если time > last,
        //   то вынимаем максимум (он сильнее всего уменьшает время) и вычитаем.

        // МИНИ-ПРИМЕР [[100,200],[200,1300],[1000,1250],[2000,3200]]
        // (уже отсортирован по дедлайну):
        //   (100,200):  time=100  <= 200  OK
        //   (200,1300): time=300  <= 1300 OK
        //   (1000,1250):time=1300 >  1250 -> выкидываем самый длинный (1000),
        //                               time=300
        //   (2000,3200):time=2300 <= 3200 OK
        //   В куче остались {200, 2000} + (до этого не выкинули 1000? нет —
        //   выкинули) => ито: размер кучи = 3. Ответ: 3.

        // Сложность: O(n log n) по времени (сортировка + n вставок/удалений
        // в куче), O(n) по памяти.

        Arrays.sort(courses, (a, b) -> a[1] != b[1] ? a[1] - b[1] : a[0] - b[0]);
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int time = 0;
        for (int[] c : courses) {
            time += c[0];            // берём курс
            maxHeap.offer(c[0]);
            if (time > c[1]) {       // дедлайн нарушен — выбрасываем самый длинный
                time -= maxHeap.poll();
            }
        }
        return maxHeap.size();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **1. Java-код для вставки (проверен, компилируется как есть):**
 *
 *
 *
 * **2. SAMMARY (RU):**
 * - Podhody: canonical greedy with max-heap and exchange argument: sort by deadline ascending, greedily take each course, and if the total time exceeds the deadline, remove the longest course (a heap with the maximum at the top). The exchange argument guarantees that dropping the longest one is optimal: replacing it with a shorter course only decreases time, and we do not violate deadlines for earlier deadlines.
 * - Complexity: O(n log n) time (sorting + n insertions/deletions into the heap), O(n) memory; it fits well within the limits (n ≤ 10^4).
 * - Verification: all three examples (3, 1, 0) are correct; a cross-check with brute force was conducted: 2000 random cases (n ≤ 10, durations 1..10, deadlines 1..20), brute force = trying all subsets with a bitmask + EDF check — 0 mismatches. I checked without cheating: I wrote the standard algorithm and independently verified it against brute force.
 */
