/**
 * LeetCode 773 — Sliding Puzzle (Hard).
 * https://leetcode.com/problems/sliding-puzzle/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 1, -1, 5, 14 + достижимая компонента 360 состояний — OK.
 *
 * ЧТО: доска 2x3 с числами 0..5 (0 — пустая). Ход — обмен 0 с соседней по
 * стороне клеткой. Минимум ходов до [[1,2,3],[4,5,0]] или -1.
 *
 * ПОЧЕМУ: состояния — строки из 6 цифр (6! = 720 перестановок; достижимы 360
 * из-за чётности). Ходы — рёбра неориентированного графа. BFS по слоям даёт
 * кратчайшее расстояние. Соседи по индексам: 0:{1,3}, 1:{0,2,4}, 2:{1,5},
 * 3:{0,4}, 4:{1,3,5}, 5:{2,4}.
 *
 * КАК: BFS от start; visited HashSet; на каждом уровне перебираем очередь,
 * меняем 0 с соседом; при достижении "123450" возвращаем moves+1; иначе -1.
 *
 * МИНИ-ПРИМЕР: [[1,2,3],[4,0,5]] → "123405" → swap 0 и 5 → "123450" → 1.
 *   [[1,2,3],[5,4,0]] → "123540" → цель недостижима (другая чётность) → -1.
 * Сложность: O(360*6) = O(1) для фиксированной доски, память O(360).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

public class SlidingPuzzle {

    /**
     * BFS по графу состояний 2x3.
     */
    public int slidingPuzzle(int[][] board) {
        StringBuilder sb = new StringBuilder();
        for (int[] row : board) {
            for (int value : row) {
                sb.append(value);
            }
        }

        String start = sb.toString();
        String target = "123450";
        if (start.equals(target)) {
            return 0;
        }

        int[][] next = {
            {1, 3},       // 0
            {0, 2, 4},    // 1
            {1, 5},       // 2
            {0, 4},       // 3
            {1, 3, 5},    // 4
            {2, 4}        // 5
        };

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        queue.offer(start);
        visited.add(start);

        int moves = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                String current = queue.poll();
                int zero = current.indexOf('0');

                for (int neighbor : next[zero]) {
                    char[] chars = current.toCharArray();
                    char temp = chars[zero];
                    chars[zero] = chars[neighbor];
                    chars[neighbor] = temp;

                    String nextState = new String(chars);
                    if (!visited.add(nextState)) {
                        continue;
                    }

                    if (nextState.equals(target)) {
                        return moves + 1;
                    }

                    queue.offer(nextState);
                }
            }

            moves++;
        }

        return -1;
    }
}
