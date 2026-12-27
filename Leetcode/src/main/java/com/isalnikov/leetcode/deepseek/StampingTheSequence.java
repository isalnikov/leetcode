/**
 * LeetCode 936 — Stamping The Sequence (Hard).
 * https://leetcode.com/problems/stamping-the-sequence/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры + 3000 маленьких случаев против BFS, 1000 сконструированных,
 * стресс n=1000 (~9 мс).
 *
 * ЧТО: stamp, target <= 1000; из "?"*len(target) штампами получить target;
 * вернуть последовательность левых индексов (<=10*len) или [].
 *
 * ПОЧЕМУ: обратное «стирание»: окно можно стереть, если все его не-'?'
 * совпадают со stamp и есть что стирать; очередь окон + match/mismatch,
 * обновление соседних окон при стирании позиции; O(n*m); порядок стирания
 * обратен порядку штамповки; каждый шаг стирает >=1 символ → ходов <= n.
 *
 * МИНИ-ПРИМЕР: "abc"/"ababc": стираем окно 2 ("abc"), затем окно 0 ("ab?")
 * → [2,0] → разворот [0,2].
 * Сложность: O(n*m) время, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class StampingTheSequence {

    /**
     * Обратное стирание с очередью и счётчиками совпадений/несовпадений.
     */
    public int[] movesToStamp(String stamp, String target) {
        int n = target.length();
        int m = stamp.length();
        if (m > n) return new int[0];

        char[] cur = target.toCharArray();
        int windows = n - m + 1;
        int[] mismatch = new int[windows];
        int[] match = new int[windows];
        boolean[] applied = new boolean[windows];
        boolean[] queued = new boolean[windows];
        ArrayDeque<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < windows; i++) {
            for (int j = 0; j < m; j++) {
                if (cur[i + j] == '?') continue;
                if (cur[i + j] == stamp.charAt(j)) {
                    match[i]++;
                } else {
                    mismatch[i]++;
                }
            }
            if (mismatch[i] == 0 && match[i] > 0) {
                q.add(i);
                queued[i] = true;
            }
        }

        List<Integer> reversed = new ArrayList<>();
        int remaining = n;

        while (!q.isEmpty()) {
            int i = q.poll();
            if (applied[i] || mismatch[i] != 0 || match[i] == 0) continue;

            applied[i] = true;
            reversed.add(i);

            for (int p = i; p < i + m; p++) {
                if (cur[p] == '?') continue;
                char c = cur[p];
                cur[p] = '?';
                remaining--;

                int lo = Math.max(0, p - m + 1);
                int hi = Math.min(p, n - m);
                for (int k = lo; k <= hi; k++) {
                    if (applied[k]) continue;
                    int j = p - k;
                    if (stamp.charAt(j) == c) {
                        match[k]--;
                    } else {
                        mismatch[k]--;
                    }
                    if (!queued[k] && mismatch[k] == 0 && match[k] > 0) {
                        q.add(k);
                        queued[k] = true;
                    }
                }
            }
        }

        if (remaining != 0) return new int[0];

        int[] ans = new int[reversed.size()];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = reversed.get(reversed.size() - 1 - i);
        }
        return ans;
    }
}
