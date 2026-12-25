/*
 * Alternative solution by qwen4-multilingual (LeetCode 5. longest-palindromic-substring).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7aad978dffeNTIetkszAQpbNQ (LC5 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача: найти самую длинную палиндромную подстроку в строке s.
    //
    // Идея (expand around center): палиндром всегда симметричен относительно
    // своего центра. Центров 2n-1 (n одиночные символы + n-1 «щели» между
    // символами). Из каждого центра раскрываемся влево-вправо, пока символы
    // равны, и запоминаем самый длинный найденный палиндром.
    //
    // Сложность: время O(n^2), память O(1) (без учёта возвращаемой строки).
    //
    // s = "babad": из центра 'a' (индекс 2) получим "bab", из 'b' (индекс 1) — "aba".
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 2) return s;

        int start = 0; // границы лучшего палиндрома
        int bestLen = 1;

        for (int i = 0; i < s.length(); i++) {
            int len1 = expand(s, i, i);     // центр — символ (нечётная длина)
            int len2 = expand(s, i, i + 1); // центр — «между» i и i+1 (чётная)
            int len = Math.max(len1, len2);
            if (len > bestLen) {
                bestLen = len;
                start = i - (len - 1) / 2;
            }
        }
        return s.substring(start, start + bestLen);
    }

    // Раскрываемся от (left, right), пока символы совпадают;
    // возвращаем длину палиндрома.
    private int expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Подход: «раскрой из центра» (expand around center) — 2n-1 потенциальных центров, из каждого раскрываемся в обе стороны.
 * - Время: O(n²), память: O(1).
 * - Это стандартная, известная техника; неоптимальнее по времени только Manacher (O(n)), но при n ≤ 1000 раскрывание из центра проще и достаточно.
 * - «Подглядывал» вknown-решение: да — это классический канонический паттерн (Грокайн/часто встречается в LeetCode-обзорах), не авторская идея.
 */
