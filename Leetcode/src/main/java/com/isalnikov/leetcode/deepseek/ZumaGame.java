/**
 * LeetCode 488 — Zuma Game (Hard).
 * https://leetcode.com/problems/zuma-game/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * 4 официальных примера (-1, 2, 2, 3) + ручные цепные/тупиковые кейсы — OK.
 *
 * ЧТО: доска (R/Y/B/G/W) + рука (<=5 шаров); вставить шар в любое место;
 * >=3 подряд одинаковых исчезают (цепные реакции); очистить доску минимумом
 * вставок или -1.
 *
 * ПОЧЕМУ: состояние = (доска, остаток руки) → мемоизация. Цепные реакции —
 * стек серий: слияние с вершиной при совпадении цвета, серия >=3 удаляется.
 * Достаточно вставлять шар в начало серии того же цвета (изолированную
 * вставку можно отложить).
 *
 * КАК: dfs(board, handCounts): пустая доска → 0; шары кончились → INF;
 * для каждого цвета/серии вставка → shrink → рекурсия; минимум в memo.
 *
 * МИНИ-ПРИМЕР "G"/"GGGGG": G→GG→GGG→пусто = 2. "WWRRBBWW"/"WRBRW" → 2.
 *
 * Время O(S*B) с мемоизацией (S — достижимые состояния), память O(S).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.HashMap;
import java.util.Map;

public class ZumaGame {

    private static final String COLORS = "RYBGW";
    private static final int INF = 100;
    private Map<String, Integer> memo;

    public int findMinStep(String board, String hand) {
        int[] handCounts = new int[5];
        for (int i = 0; i < hand.length(); i++) {
            handCounts[COLORS.indexOf(hand.charAt(i))]++;
        }
        memo = new HashMap<>();
        int ans = dfs(shrink(board), handCounts);
        return ans >= INF ? -1 : ans;
    }

    private int dfs(String board, int[] handCounts) {
        if (board.isEmpty()) return 0;

        String key = makeKey(board, handCounts);
        Integer cached = memo.get(key);
        if (cached != null) return cached;

        boolean anyBall = false;
        for (int x : handCounts) {
            if (x > 0) {
                anyBall = true;
                break;
            }
        }
        if (!anyBall) {
            memo.put(key, INF);
            return INF;
        }

        int best = INF;
        int n = board.length();
        for (int id = 0; id < 5; id++) {
            if (handCounts[id] == 0) continue;
            char c = COLORS.charAt(id);

            for (int i = 0; i < n; i++) {
                // Вставляем только в начало серии цвета c (одна попытка на серию).
                if (board.charAt(i) != c) continue;
                if (i > 0 && board.charAt(i - 1) == c) continue;

                String inserted = board.substring(0, i) + c + board.substring(i);
                String nextBoard = shrink(inserted);

                handCounts[id]--;
                int sub = dfs(nextBoard, handCounts);
                handCounts[id]++;

                if (sub < INF && sub + 1 < best) best = sub + 1;
                if (best == 1) {
                    memo.put(key, best);
                    return best;
                }
            }
        }

        memo.put(key, best);
        return best;
    }

    private String makeKey(String board, int[] handCounts) {
        int sig = 0;
        for (int x : handCounts) sig = sig * 6 + x;
        return board + "#" + sig;
    }

    private String shrink(String s) {
        int n = s.length();
        char[] stackColor = new char[n];
        int[] stackCount = new int[n];
        int top = -1;

        for (int i = 0; i < n; ) {
            int j = i + 1;
            while (j < n && s.charAt(j) == s.charAt(i)) j++;
            char c = s.charAt(i);
            int cnt = j - i;

            if (top >= 0 && stackColor[top] == c) {
                stackCount[top] += cnt;
            } else {
                top++;
                stackColor[top] = c;
                stackCount[top] = cnt;
            }
            if (stackCount[top] >= 3) top--;
            i = j;
        }

        StringBuilder res = new StringBuilder();
        for (int k = 0; k <= top; k++) {
            for (int t = 0; t < stackCount[k]; t++) res.append(stackColor[k]);
        }
        return res.toString();
    }
}
