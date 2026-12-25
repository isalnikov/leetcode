/*
 * Alternative solution by qwen4-multilingual (LeetCode 72. edit-distance).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a29572bffeYo6e510WkB0m4W (LC72 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 72 — Edit Distance (Левенштейн).
    // Минимум вставок/удалений/замен, чтобы превратить word1 в word2.
    // ДП: dp[i][j] — расстояние между word1[0..i) и word2[0..j).
    // Рекуррентность: если последние символы равны — dp[i][j] = dp[i-1][j-1],
    // иначе 1 + min(вставка dp[i][j-1], удаление dp[i-1][j], замена dp[i-1][j-1]).
    //	comпл. O(m*n) время; сжимаем до двух строк — O(min(m,n)) память.
    public int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        // Строки: предыдущая и текущая строки ДП.
        int[] prev = new int[n + 1], cur = new int[n + 1];
        // Базовый случай: word2[0..j) из пустой строки = j вставок.
        for (int j = 0; j <= n; j++) prev[j] = j;
        for (int i = 1; i <= m; i++) {
            // Базовый случай: word1[0..i) из пустой = i удалений.
            cur[0] = i;
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    cur[j] = prev[j - 1]; // символы совпали — операция не нужна
                } else {
                    cur[j] = 1 + Math.min(prev[j - 1],      // замена
                                 Math.min(prev[j],          // удаление
                                          cur[j - 1]));     // вставка
                }
            }
            int[] tmp = prev; prev = cur; cur = tmp; // перенос строки
        }
        return prev[n];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классическое ДП Левенштейна: `dp[i][j]` — минимальные операции для префиксов. При равенстве символов берём диагональ, иначе 1 + минимум из вставки/удаления/замены. Сожал до двух строк, поэтому O(m·n) время и O(min(m,n)) память — лучший разумный вариант. Метод well-known (стандартная задача на ДП), без подглядываний; просто написал по памяти.
 */
