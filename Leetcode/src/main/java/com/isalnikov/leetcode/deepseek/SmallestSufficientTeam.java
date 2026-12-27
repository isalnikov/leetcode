/**
 * LeetCode 1125 — Smallest Sufficient Team (Hard).
 * https://leetcode.com/problems/smallest-sufficient-team/
 * Accepted (Java). Arbiter: выбран A (qwen4-multilingual) — пришёл первым;
 * примеры [0,2]/[0] + 300 случайных тестов против перебора подмножеств.
 *
 * ЧТО: req_skills <=16, people <=60; вернуть индексы минимального набора
 * людей, покрывающего все навыки.
 *
 * ПОЧЕМУ: битовая маска навыков; каждый человек — маска его навыков;
 * dp[mask] — минимум людей; переход nmask = mask | pm; parentMask/parentPerson
 * для восстановления. In-place безопасен: повторное применение идемпотентно.
 * O(P * 2^n) ~ 4M.
 *
 * МИНИ-ПРИМЕР: ["java","nodejs","reactjs"], [["java"],["nodejs"],
 * ["nodejs","reactjs"]]: маски 001,010,110; full=111 → 2 человека [0,2].
 * Сложность: O(P * 2^n) время, O(2^n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SmallestSufficientTeam {

    /**
     * Битовый DP по маскам навыков.
     */
    public int[] smallestSufficientTeam(String[] req_skills, List<List<String>> people) {
        int n = req_skills.length;
        Map<String, Integer> bit = new HashMap<>();
        for (int i = 0; i < n; i++) bit.put(req_skills[i], i);

        int P = people.size();
        int[] pm = new int[P];
        for (int p = 0; p < P; p++) {
            int m = 0;
            for (String s : people.get(p)) {
                Integer b = bit.get(s);
                if (b != null) m |= 1 << b;
            }
            pm[p] = m;
        }

        int full = (1 << n) - 1;
        final int INF = Integer.MAX_VALUE / 2;
        int[] dp = new int[full + 1];
        int[] parentMask = new int[full + 1];
        int[] parentPerson = new int[full + 1];
        Arrays.fill(dp, INF);
        Arrays.fill(parentMask, -1);
        dp[0] = 0;

        for (int p = 0; p < P; p++) {
            int m = pm[p];
            for (int mask = 0; mask <= full; mask++) {
                if (dp[mask] >= INF) continue;
                int nmask = mask | m;
                if (dp[nmask] > dp[mask] + 1) {
                    dp[nmask] = dp[mask] + 1;
                    parentMask[nmask] = mask;
                    parentPerson[nmask] = p;
                }
            }
        }

        List<Integer> team = new ArrayList<>();
        for (int mask = full; mask != 0; mask = parentMask[mask]) {
            team.add(parentPerson[mask]);
        }
        int[] ans = new int[team.size()];
        for (int i = 0; i < ans.length; i++) ans[i] = team.get(ans.length - 1 - i);
        return ans;
    }
}
