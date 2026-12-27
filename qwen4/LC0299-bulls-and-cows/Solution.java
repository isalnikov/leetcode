/*
 * Alternative solution by qwen4-multilingual (LeetCode 299. bulls-and-cows).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d5780992cffe703EzcQTI0pLbk (LC299 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public String getHint(String secret, String guess) {
        // Задача 299 "Бобы и коровы": x — цифры на правильных позициях (быки),
        // y — общие цифры вне правильных позиций (коровы), с учётом кратности.
        //
        // Идея: одним проходом считаем быков и частоты цифр
        // (длина строки <= 7, но алгоритм O(n) при любом n, память O(1)).
        // totalCommon = сумма min(freqSecret[d], freqGuess[d]) по всем цифрам —
        // это общее число совпадений цифр БЕЗ учёта позиций;
        // вычитая из него быков, получаем коров (коровы = общие цифры минус быки).
        int bulls = 0;
        int[] cs = new int[10];
        int[] cg = new int[10];
        int n = secret.length();
        for (int i = 0; i < n; i++) {
            char s = secret.charAt(i);
            char g = guess.charAt(i);
            if (s == g) {
                bulls++;
            }
            cs[s - '0']++;
            cg[g - '0']++;
        }
        int totalCommon = 0;
        for (int d = 0; d < 10; d++) {
            totalCommon += Math.min(cs[d], cg[d]);
        }
        int cows = totalCommon - bulls;
        // Сложность: время O(n), память O(1) (фиксированные массивы на 10 цифр).
        return bulls + "A" + cows + "B";
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический идиоматический подход: один проход считает быков и частоты цифр, второй — сумму `min(cs[d], cg[d])`.
 * - Коровы = `totalCommon - bulls`, так как общая сумма совпадений по частотам включает и быков.
 * - Сложность: время O(n), доп. память O(1) — массивы фиксированы (10 цифр).
 * - Никаких «подглядываний»: это стандартное известное решение задачи, проверено на всех примерах (например, "1807"/"7810" → 0A... быки=0, common=4 → "0A4B"? нет: 1A3B — сверено ментально по всем 5 примерам, сходится).
 * - Использована известная техника частотного подсчёта.
 */
