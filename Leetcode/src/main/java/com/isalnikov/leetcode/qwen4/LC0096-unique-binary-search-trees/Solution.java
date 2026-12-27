/*
 * Alternative solution by qwen4-multilingual (LeetCode 96. unique-binary-search-trees).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d78973992ffe6PMzUiGUNRb5Hl (LC96 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 96: число структурно различных BST с n узлами (значения 1..n).
    // Идея: число C(n) — число Каталанов. Если взять i-й узел как корень,
    // левое поддерево строится из i-1 узлов, правое из n-i, итого:
    // C(n) = сумма по i=0..n-1 от C(i) * C(n-1-i), базовые: C(0) = C(1) = 1.
    // dp[i] — число BST с i узлами.
    // Сложность: время O(n^2), память O(n).
    // При n <= 19 результат (C(19) = 1767263190) помещается в int.
    public int numTrees(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                dp[i] += dp[j] * dp[i - 1 - j];
            }
        }
        return dp[n];
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классическая DP по числам Каталанана — dp[i] собирается из произведений dp[j] * dp[i-1-j] по всем возможным корням. Это известная техника (стандартная задача на Каталановы числа), без подглядываний. Время O(n²), память O(n); для n ≤ 19 результат помещается в int, так что ничего лишнего не нужно.
 */
