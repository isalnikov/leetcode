/*
 * Alternative solution by qwen4-multilingual (LeetCode 207. course-schedule).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7721256bffeBqMNIgA2OqXGqr (LC207 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 207 "Course Schedule": можно ли закончить все курсы,
    // если есть зависимости-предпосылки [a, b] (b перед a)?
    // Это проверка ацикличности ориентированного графа.
    //
    // Идея: топологическая сортировка алгоритмом Кана (BFS).
    // Считаем входящие степени (in-degree) всех курсов; кладем в очередь
    // курсы с in-degree == 0 (их можно брать сразу). Каждый раз, «беря»
    // курс, уменьшаем in-degree его последователей. Если в итоге обработали
    // все V курсов — цикла нет (граф ацикличен); если очередь опустела раньше,
    // остаток cursosLocked в цикле — ответа «нет».
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // Граф: список смежности + входящие степени
        List<List<Integer>> graph = new ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        int[] inDegree = new int[numCourses];

        // Ребро b -> a: после b можно брать a
        for (int[] p : prerequisites) {
            graph.get(p[1]).add(p[0]);
            inDegree[p[0]]++;
        }

        // Очередь курсов без зависимостей
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
            }
        }

        int processed = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            processed++;
            for (int next : graph.get(course)) {
                if (--inDegree[next] == 0) {
                    queue.add(next);
                }
            }
        }

        // Обработали все курсы => граф ацикличен => все курсы закончены
        return processed == numCourses;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - **Подход:** топологическая сортировка алгоритмом Кана (BFS) — очередь курсов с нулевой входящей степенью, уменьшение in-degree соседей, проверка что обработаны все V курсов.
 * - **Идея/инсайт:** если цикл есть, курсы в нём никогда не «разблокируются» — их in-degree не станет нулём, значит очередь опустеет раньше.
 * - **Сложность:** O(V + E) по времени (V=2000, E≤5·10⁴), O(V + E) по памяти.
 * - **Техника:** классический алгоритм Кана, без подглядываний — стандартное решение для проверки ацикличности.
 */
