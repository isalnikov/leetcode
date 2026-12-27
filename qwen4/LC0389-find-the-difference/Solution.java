/*
 * Alternative solution by qwen4-multilingual (LeetCode 389. find-the-difference).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56aad11dffeV53aPYjBSjzRod (LC389 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // LC 389 "Find the Difference": строка t получена перестановкой s + один дополнительный символ.
    // Найти этот дополнительный символ.
    // Идея: XOR — операция отмены (a ^ a = 0). Все символы, общие для s и t,
    // взаимно уничтожатся, а лишний символ останется один (a ^ 0 = a).
    // Работает для любого набора символов, не только a-z.
    public char findTheDifference(String s, String t) {
        // XOR всех символов s
        char res = 0;
        for (int i = 0; i < s.length(); i++) {
            res ^= s.charAt(i);
        }
        // XOR всех символов t: общие символы обнуляются, остаётся лишний
        for (int i = 0; i < t.length(); i++) {
            res ^= t.charAt(i);
        }
        return res; //复杂度 O(n) время, O(1) память — классический приём XOR-отмены
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Подход: XOR всех символов s, затем XOR всех символов t; общие символы уничтожаются, лишний остаётся.
 * - Сложность: O(n) по времени, O(1) по памяти — оптимально.
 * - Использовал известный приём XOR-отмены (стандартное решение LC 389), без подсказок/подглядывания.
 * - Работает для любого набора символов, включая не-строчные.
 */
