/*
 * Alternative solution by qwen4-multilingual (LeetCode 318. maximum-product-of-word-lengths).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d574b6420ffeC3V7NG005U1U5g (LC318 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int maxProduct(String[] words) {
        // Задача: найти максимум произведений длин двух слов,
        // не имеющих общих букв (i != j).
        //
        // Идея (битовая маска): каждое слово сжимаем в 26-битную маску,
        // где бит k == 1 означает, что буква 'a'+k встречается в слове.
        // Два слова не пересекаются <=> (mask[i] & mask[j]) == 0.
        //
        // Сложность: O(n^2) по парам слов, O(n) память (умножение длин, не масок).
        int n = words.length;
        int[] mask = new int[n];
        for (int i = 0; i < n; i++) {
            int m = 0;
            for (int k = 0; k < words[i].length(); k++) {
                m |= 1 << (words[i].charAt(k) - 'a');
            }
            mask[i] = m;
        }

        int best = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                // маски не пересекаются — общий буквы нет
                if ((mask[i] & mask[j]) == 0) {
                    best = Math.max(best, words[i].length() * words[j].length());
                }
            }
        }
        return best;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический подход с битовыми масками: каждое слово кодируется 26-битной маской букв, пересечение проверяется через `&` за O(1).
 * - Сложность: время O(n²) (n ≤ 1000 → ~500k итераций), память O(n).
 * - Важно: берём произведение длин слов (`length()`), а не масок.
 * - Приём известный (стандартная техника для этой задачи), без подглядываний в решения — реализация по описанию.
 */
