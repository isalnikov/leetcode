/**
 * LeetCode 782 — Transform to Chessboard (Hard).
 * https://leetcode.com/problems/transform-to-chessboard/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 2, 0, -1 + исчерпывающий BFS на всех досках n=2,3,4 — 0 расхождений.
 *
 * ЧТО: обмен любых двух строк или столбцов; минимум ходов до шахматной доски
 * (соседние по стороне клетки различны) или -1.
 *
 * ПОЧЕМУ: XOR-инвариант 2x2: a[i][j]^a[i][0]^a[0][j]^a[0][0] должен быть 0,
 * иначе -1. Тогда строки двух типов (равна первой / комплемент), столбцы тоже.
 * Типы должны чередоваться 0101/1010; число типов 0 = (n+1)/2 или n/2.
 * Каждое несовпадение с шаблоном — строка не на месте; один обмен исправляет
 * 2 несовпадения → несовпадения/2. Минимум по двум шаблонам; строки и столбцы
 * независимы → ответ = rowMoves + colMoves.
 *
 * МИНИ-ПРИМЕР 1: [[0,1,1,0],[0,1,1,0],[1,0,0,1],[1,0,0,1]] → типы строк
 *   [0,0,1,1] → 1 обмен; типы столбцов [0,1,1,0] → 1 обмен; итого 2.
 * МИНИ-ПРИМЕР 2: [[1,0],[1,0]] → типы строк [0,0], нужен 0 и 1 → -1.
 * Сложность: O(n^2) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

public class TransformToChessboard {

    /**
     * Минимальное число обменов строк/столбцов до шахматной доски или -1.
     */
    public int movesToChessboard(int[][] board) {
        int n = board.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if ((board[i][j] ^ board[i][0] ^ board[0][j] ^ board[0][0]) != 0) {
                    return -1;
                }
            }
        }

        int[] rowType = new int[n];
        for (int i = 0; i < n; i++) {
            rowType[i] = (board[i][0] == board[0][0]) ? 0 : 1;
        }

        int[] colType = new int[n];
        for (int j = 0; j < n; j++) {
            colType[j] = (board[0][j] == board[0][0]) ? 0 : 1;
        }

        int rowMoves = minSwaps(rowType, n);
        int colMoves = minSwaps(colType, n);
        if (rowMoves == -1 || colMoves == -1) {
            return -1;
        }
        return rowMoves + colMoves;
    }

    private int minSwaps(int[] type, int n) {
        int count0 = 0;
        for (int t : type) {
            if (t == 0) {
                count0++;
            }
        }

        int best = Integer.MAX_VALUE;
        for (int start = 0; start <= 1; start++) {
            int required0 = (start == 0) ? (n + 1) / 2 : n / 2;
            if (count0 != required0) {
                continue;
            }

            int mismatch = 0;
            for (int i = 0; i < n; i++) {
                int target = (start + i) % 2;
                if (type[i] != target) {
                    mismatch++;
                }
            }
            best = Math.min(best, mismatch / 2);
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
