/**
 * LeetCode 780 — Reaching Points (Hard).
 * https://leetcode.com/problems/reaching-points/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры (1,1,3,5)→true, (1,1,2,2)→false + BFS-брутфорс 810 000 случаев.
 *
 * ЧТО: старт (sx,sy), ходы (x+y,y) или (x,x+y). Достижима ли цель (tx,ty)?
 *
 * ПОЧЕМУ: обратный ход: из (tx,ty) вычитаем меньшую координату из большей;
 * ускорение модулем (tx%=ty / ty%=tx) — это шаги Евклида, иначе 1e9 долго.
 * Пока tx>sx && ty>sy; после цикла проверяем: tx==sx → ty>=sy и
 * (ty-sy)%tx==0; ty==sy → tx>=sx и (tx-sx)%ty==0; иначе false.
 *
 * МИНИ-ПРИМЕР: (1,1)→(3,5): обратно (3,5)→(3,2)→(1,2); tx==sx=1,
 *   (2-1)%1=0 → true (вперёд: (1,1)→(1,2)→(3,2)→(3,5)).
 *   (1,1)→(2,2): ty%=tx → 0; совпадений нет → false.
 * Сложность: O(log(max)) время (Евклид), O(1) память.
 */
package com.isalnikov.leetcode.deepseek;

public class ReachingPoints {

    /**
     * Обратный ход с ускорением модулем.
     */
    public boolean reachingPoints(int sx, int sy, int tx, int ty) {
        if (tx < sx || ty < sy) return false;
        while (tx > sx && ty > sy) {
            if (tx > ty) tx %= ty;
            else ty %= tx;
        }
        if (tx == sx && ty >= sy && (ty - sy) % tx == 0) return true;
        if (ty == sy && tx >= sx && (tx - sx) % ty == 0) return true;
        return false;
    }
}
