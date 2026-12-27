/*
 * Alternative solution by qwen4-multilingual (LeetCode 210. course-schedule-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d771b362fffeyDzmojSNXY7VRm (LC210 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // Задача: упорядочить курсы так, чтобы каждый курс шёл после своих
        // пререквизитов (рёбра b -> a), либо вернуть [], если есть цикл.
        //
        // Идея: топологическая сортировка алгоритмом Кана (BFS по входам).
        // 1) Строим список смежности и массив входящих рёбер (indegree).
        // 2) В очередь кладём все курсы с indegree == 0 (их можно брать сразу).
        // 3) Вытаскиваем курс, добавляем в ответ, уменьшаем indegree у соседей;
        //    кто достиг нуля — добавляем в очередь.
        // 4) Если обработали < numCourses курсов — в графе есть цикл, ответ [].
        //
        // Сложность: O(V + E) по времени и O(V + E) по памяти.
        List<List<Integer>> graph = new ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        int[] indegree = new int[numCourses];

        for (int[] p : prerequisites) {
            int a = p[0], b = p[1]; // взять b до a: ребро b -> a
            graph.get(b).add(a);
            indegree[a]++;
        }

        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) queue.add(i);
        }

        int[] order = new int[numCourses];
        int idx = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            order[idx++] = course;
            for (int next : graph.get(course)) {
                if (--indegree[next] == 0) queue.add(next);
            }
        }

        return idx == numCourses ? order : new int[0];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Использован классический алгоритм Кана (топосортировка через BFS по indegree) — известная техника для задачи 210, без подглядываний.
 * Сложность: время O(V + E), память O(V + E), где V = numCourses, E = число рёбер пререквизитов.
 * Если обработано меньше V курсов — в графе цикл, возвращается пустой массив.
 */
