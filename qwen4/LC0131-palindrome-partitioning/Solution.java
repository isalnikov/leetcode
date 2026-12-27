/*
 * Alternative solution by qwen4-multilingual (LeetCode 131. palindrome-partitioning).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d784a732fffe0EkaAzPAcokIgD (LC131 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/**
 * LeetCode 131 — Palindrome Partitioning.
 * Задача: разрезать строку s так, чтобы каждая часть была палиндромом;
 * вернуть все возможные такие разбиения.
 *
 * Идея:
 * 1) Динамическим программированием предвычисляем таблицу isPal[i][j] —
 *    является ли s[i..j] палиндромом. Рекуррентно: s[i]==s[j] и (j-i<2 или isPal[i+1][j-1]).
 *    i идёт справа налево, j — слева направо, чтобы зависимые ячейки были уже готовы.
 * 2) Далее бэктрекинг: на каждом шаге пробуем все префиксы текущей суффикса,
 *    которые оказались палиндромами (за O(1) по таблице), добавляем их в текущее
 *    разбиение и рекурсивно обрабатываем остаток.
 *
 * Сложность: O(n^2 * 2^n) время (2^n разбиений в худшем случае, например "aaaa"),
 * O(n^2) память под таблицу палиндромов (плюс стек и результат).
 */
class Solution {
    public List<List<String>> partition(String s) {
        int n = s.length();
        // Таблица палиндромов: isPal[i][j] == true, если s[i..j] — палиндром.
        boolean[][] isPal = new boolean[n][n];
        // Заполняем таблица: i справа налево, j слева направо.
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j) && (j - i < 2 || isPal[i + 1][j - 1])) {
                    isPal[i][j] = true;
                }
            }
        }

        List<List<String>> result = new ArrayList<>();
        backtrack(s, isPal, 0, new ArrayList<>(), result);
        return result;
    }

    // Бэктрекинг: start — начало текущего суффикса, path — текущее разбиение.
    private void backtrack(String s, boolean[][] isPal, int start,
                           List<String> path, List<List<String>> result) {
        // Дошли до конца строки — имеем COMPLETE корректное разбиение.
        if (start == s.length()) {
            result.add(new ArrayList<>(path));
            return;
        }
        // Пробуем каждый палиндромный префикс s[start..end].
        for (int end = start; end < s.length(); end++) {
            if (isPal[start][end]) {
                path.add(s.substring(start, end + 1));       // берём палиндром
                backtrack(s, isPal, end + 1, path, result);  // рекурсия на остатке
                path.remove(path.size() - 1);                // откат (backtracking)
            }
        }
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: DP-таблица `isPal[i][j]` за O(n²) + бэктрекинг по всем палиндромным префиксам.
 * - Проверка палиндрома в бэктрекинге — за O(1) по предвычисленной таблице.
 * - Сложность: время O(n² · 2ⁿ) (худший случай — все «a»), память O(n²).
 * - Это стандартная известная техника (DP + backtracking), без подглядываний; n ≤ 16, так что 2ⁿ разбиений приемлемы.
 */
