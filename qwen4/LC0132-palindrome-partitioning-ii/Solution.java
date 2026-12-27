/*
 * Alternative solution by qwen4-multilingual (LeetCode 132. palindrome-partitioning-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7848b1fbffeJCzYL7RQFhiHYZ (LC132 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int minCut(String s) {
        // Задача 132: разрезать строку s на палиндромные подстроки
        // так, чтобы число разрезов было минимальным.
        //
        // Идея: ДП.
        // 1) isPal[i][j] — ли s[i..j] палиндром.
        //    s[i..j] палиндром <=> s[i]==s[j] и (длина<=2 или s[i+1..j-1] палиндром).
        //    Перебираем i справа налево, чтобы isPal[i+1][j-1] уже было вычислено.
        // 2) cut[i] — минимальное число разрезов для префикса s[0..i].
        //    Базово cut[i]=i (каждый символ отдельно — худший случай).
        //    Переход: если s[j..i] — палиндром, то
        //    cut[i] = min(cut[i], cut[j-1] + 1), при j==0 всего 0 разрезов.
        //
        // Сложность: время O(n^2), память O(n^2). n <= 2000 — проходит.
        int n = s.length();
        boolean[][] isPal = new boolean[n][n];
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j) && (j - i < 2 || isPal[i + 1][j - 1])) {
                    isPal[i][j] = true;
                }
            }
        }
        int[] cut = new int[n];
        for (int i = 0; i < n; i++) {
            cut[i] = i; // худший случай: все символы по отдельности
            for (int j = 0; j <= i; j++) {
                if (isPal[j][i]) {
                    int candidate = (j == 0) ? 0 : cut[j - 1] + 1;
                    if (candidate < cut[i]) {
                        cut[i] = candidate;
                    }
                }
            }
        }
        return cut[n - 1];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический двУхшаговый ДП (задача 132), без трюков: сначала таблица палиндромов `isPal`, затем `cut[i]` по всем палиндромным суффиксам `s[j..i]`.
 * - Сложность: время и память O(n²) (~4 млн операций при n=2000), что оптимально для этой задачи.
 * - Использована известная техника (стандартное DP-решение), без подглядывания к конкретным решениям.
 * - Оптимизация не требуется: даже наивный двойной цикл проходит по времени с большим запасом.
 */
