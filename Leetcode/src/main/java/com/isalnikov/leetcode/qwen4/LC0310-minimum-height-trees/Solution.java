/*
 * Alternative solution by qwen4-multilingual (LeetCode 310. minimum-height-trees).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d57593379ffeOARteZTEmXfhyo (LC310 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // Задача 310: найти ВСЕ корни минимальной высоты дерева.
    //
    // Идея: корень минимальной высоты всегда лежит в центре дерева,
    // а центр получается «подрезкой» листьев послойно (топологическая сортировка):
    // одновременно удаляем все текущие листья, их соседи становятся новыми
    // листьями; когда остаётся <= 2 узлов, это и есть корень/корни.
    // Ключевой факт: у дерева ровно 1 или 2 центра ( середина диаметра ),
    // поэтому оставшиеся узлы и есть ответ.
    //
    // Сложность: O(n) по времени и O(n) по памяти, т.к. каждый узел и ребро
    // обрабатываются константное число раз (каждый узел удаляется ровно один раз).
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if (n == 1) return List.of(0);

        // Граф: список смежности + степени вершин
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        int[] degree = new int[n];
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
            degree[e[0]]++;
            degree[e[1]]++;
        }

        // Стартовый слой — все листья (степень 1)
        List<Integer> leaves = new ArrayList<>();
        for (int i = 0; i < n; i++)
            if (degree[i] == 1) leaves.add(i);

        int remaining = n;
        // Подрезаем слои, пока не останется <= 2 узлов — они и есть центры
        while (remaining > 2) {
            remaining -= leaves.size();
            List<Integer> newLeaves = new ArrayList<>();
            for (int leaf : leaves) {
                for (int nb : adj.get(leaf)) {
                    if (--degree[nb] == 1) newLeaves.add(nb);
                }
            }
            leaves = newLeaves;
        }
        return leaves;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Резюме: применён классический метод «подрезки листьев» (топологическая сортировка по слоям) — итеративно удаляются все листья, пока не останется ≤2 узлов; они и являются корнями дерева минимальной высоты. Временная и пространственная сложность O(n), один проход по рёбрам. Техника известная (центр дерева / середина диаметра), без подглядываний — стандартное решение LeetCode 310.
 */
