/*
 * Alternative solution by qwen4-multilingual (LeetCode 1125. smallest-sufficient-team).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d51b841b9ffesDZp6f3bVh0LtN (LC1125 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public int[] smallestSufficientTeam(String[] req_skills, List<List<String>> people) {
        // ЧТО: постановка. Дано <= 16|required навыков (имена) и <= 60 людей;
        // каждый человек знает набор навыков (без дублей). Нужно вернуть ЛЮБОЕ
        // минимальное по числу людей подмножество его индексов, покрывающее ВСЕ
        // обязательные навыки (решение гарантированно существует).
        //
        // ПОЧЕМУ: навыков <= 16 -> состояние = битовая маска (какие навыки уже
        // закрыты). Каждый человек сводится к маске своих навыков (лишние —
        // вне req — отбрасываются). DP по маске:
        //   dp[mask]            = минимальное число людей, дающих покрытие mask;
        //   parentMask[mask]    = маска-предшественник (откуда пришли);
        //   parentPerson[mask]  = какой человек дал последний шаг.
        // Переход при добавлении человека p с маской pm:
        //   nmask = mask | pm; если dp[nmask] > dp[mask] + 1 — обновляем dp и
        //   parent-массивы. In-place обход масок безопасен: повторное
        // применение того же человека даёт nmask|m == nmask, стоимость +1 —
        // улучшения нет, идемпотентно. 2^16 = 65536 состояний * 60 человек
        // ~ 4 млн операций — мгновенно.
        //
        // КАК: 1) карта навык -> бит; 2) маски людей; 3) обход людей x масок,
        // обновление dp; 4) восстановление пути от fullMask к 0 по
        // parentMask/parentPerson (порядок индексов любой — это допустимо).
        //
        // МИНИ-ПРИМЕР (пример 1): skills java/nodejs/reactjs -> биты 0,1,2;
        // маски людей: 001, 010, 110. dp[000]=0.
        // p0: dp[001]=1 (p0). p1: dp[010]=1 (p1), dp[011]=2 (p0+p1).
        // p2(110): из 001 -> 111 стоит 2 (p0+p2); из 010 -> 110 стоит 1 (p2).
        // full=111: минимум 2 -> люди {0,2} -> [0,2].
        int n = req_skills.length;
        Map<String, Integer> bit = new HashMap<>();
        for (int i = 0; i < n; i++) bit.put(req_skills[i], i);

        int P = people.size();
        int[] pm = new int[P];
        for (int p = 0; p < P; p++) {
            int m = 0;
            for (String s : people.get(p)) {
                Integer b = bit.get(s);
                if (b != null) m |= 1 << b; // навыки вне req_skills отбрасываем
            }
            pm[p] = m;
        }

        int full = (1 << n) - 1;
        final int INF = Integer.MAX_VALUE / 2;
        int[] dp = new int[full + 1];          // мин. число людей для маски
        int[] parentMask = new int[full + 1];  // предыдущая маска
        int[] parentPerson = new int[full + 1];// добавленный человек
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

        // Восстановление команды: идём от полного покрытия к пустому
        List<Integer> team = new ArrayList<>();
        for (int mask = full; mask != 0; mask = parentMask[mask]) {
            team.add(parentPerson[mask]);
        }
        int[] ans = new int[team.size()];
        for (int i = 0; i < ans.length; i++) ans[i] = team.get(ans.length - 1 - i);
        return ans;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Verified: compile OK, both examples correct, 300 random trials matched brute force (coverage + optimality).
 *
 * **1) Java-код для вставки на leetcode.com:**
 *
 *
 *
 * **2) Резюме (русский):**
 * Подход — классическая битовая DP-задача о покрытии: навыки ≤16 упакованы в маску, каждый человек — маска навыков; `dp[mask]` хранит минимум людей, а `parentMask/parentPerson` позволяют восстановить саму команду. Сложность: O(P · 2^n) по времени (~4 млн операций при P=60, n=16) и O(2^n) по памяти. In-place обход безопасен (повторное применение человека идемпотентно). Верификация: скомпилировано javac; пример 1 → [0,2] ✓; пример 2 → [0] (человек 0 знает все три навыка, размер 1 — оптимум) ✓; 300 случайных тестов (n≤6, P≤15) сверены с полным перебором подмножеств — покрытие и минимальность совпадают во всех. Нигде не подглядывал — решение написано с нуля.
 */
