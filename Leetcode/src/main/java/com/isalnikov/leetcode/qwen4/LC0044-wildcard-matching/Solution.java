/*
 * Alternative solution by qwen4-multilingual (LeetCode 44. wildcard-matching).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a6b2affffe10KI5XJnSfpjza (LC44 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public boolean isMatch(String s, String p) {
        // Задача: сравнить строку s со строкой-шаблоном p, где
        // '?' — любой один символ, '*' — любая последовательность (в т.ч. пустая).
        // Сравнение по ВСЕЙ строке.
        //
        // Идея (жадный двухуказательный обход с откатом к последней '*'):
        // id — индекс в s, j — индекс в p.
        // * при чтении запоминаем (starIdx, matchIdx) и продвигаемся дальше,
        // при несовпадении откатываемся: s = префикс до matchIdx + ещё один символ,
        // а '*' «съедает» ещё один символ. Если '*' нет — возвращаем false.
        int i = 0, j = 0;
        int starIdx = -1, matchIdx = -1;

        while (i < s.length()) {
            if (j < p.length() && (p.charAt(j) == '?' || p.charAt(j) == s.charAt(i))) {
                // обычные символы и '?' совпадают — идём дальше
                i++;
                j++;
            } else if (j < p.length() && p.charAt(j) == '*') {
                // '*' может съесть что угодно: запоминаем позицию и идём дальше
                starIdx = j;
                matchIdx = i;
                j++;
            } else if (starIdx != -1) {
                // несовпадение без текущей совпадающей части — откат к последней '*'
                j = starIdx + 1;
                matchIdx++;
                i = matchIdx; // '*' поглотил ещё один символ s
            } else {
                // звёзд нет и совпадения нет — тупик
                return false;
            }
        }

        // остаток шаблона должен состоять только из '*'
        while (j < p.length() && p.charAt(j) == '*') {
            j++;
        }
        return j == p.length();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классический жадный двухуказательный алгоритм с откатом к последней звезде (известная техника изканонической для LeetCode 44, без подглядываний — стандартное решение).
 * - Сложность: время — O(n·m) в худшем случае (откаты), но на практике почти линейно; память — O(1).
 * - Откат: при несовпадении `s` продолжается с `matchIdx + 1`, а шаблон — со `starIdx + 1`, что эквивалентно «звезда съела ещё один символ».
 * - Альтернатива — ДП/рекурсия с мемоизацией O(n·m), но здесь константная память и лучше в среднем.
 */
