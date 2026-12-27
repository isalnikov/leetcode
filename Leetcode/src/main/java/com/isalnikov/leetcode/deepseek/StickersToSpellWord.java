/**
 * LeetCode 691 — Stickers to Spell Word (Hard).
 * https://leetcode.com/problems/stickers-to-spell-word/
 * Accepted (Java). Arbiter: выбран A (qwen4) — первым завершил;
 * 20000 случайных малых кейсов против BFS — 0 расхождений; n=15 — 33 мс.
 *
 * ЧТО: стикеры — мешки букв (экземпляры неограниченны, буквы копии — раз);
 * собрать target минимумом стикеров или -1.
 *
 * ПОЧЕМУ: битовая маска покрытых позиций target; жадное назначение букв
 * стикера на первые непокрытые позиции с той же буквой; next ⊇ mask →
 * возрастающий обход масок = топологический порядок. dp[mask] = min стикеров.
 *
 * МИНИ-ПРИМЕР ["with","example","science"], "thehat" → 3:
 *   "with" → t,h; "with" → вторая пара h,t; "example" → e,a.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class StickersToSpellWord {

    /**
     * Задача: минимум стикеров, чтобы собрать target.
     */
    public int minStickers(String[] stickers, String target) {
        int n = target.length();
        int full = (1 << n) - 1;

        int[][] pos = new int[26][];
        for (int c = 0; c < 26; c++) {
            int cnt = 0;
            for (int i = 0; i < n; i++) {
                if (target.charAt(i) - 'a' == c) cnt++;
            }
            pos[c] = new int[cnt];
            int k = 0;
            for (int i = 0; i < n; i++) {
                if (target.charAt(i) - 'a' == c) pos[c][k++] = i;
            }
        }

        int[][] stickerCnt = new int[stickers.length][26];
        for (int s = 0; s < stickers.length; s++) {
            for (int i = 0; i < stickers[s].length(); i++) {
                stickerCnt[s][stickers[s].charAt(i) - 'a']++;
            }
        }

        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask <= full; mask++) {
            if (dp[mask] == -1) continue;
            for (int[] cnt : stickerCnt) {
                int next = mask;
                for (int c = 0; c < 26; c++) {
                    int need = cnt[c];
                    if (need == 0) continue;
                    for (int p : pos[c]) {
                        if (need == 0) break;
                        if ((next & (1 << p)) == 0) {
                            next |= 1 << p;
                            need--;
                        }
                    }
                }
                if (next != mask && (dp[next] == -1 || dp[next] > dp[mask] + 1)) {
                    dp[next] = dp[mask] + 1;
                }
            }
        }
        return dp[full];
    }
}
