/*
 * Alternative solution by qwen4-multilingual (LeetCode 68. text-justification).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a30651cffeOKL9C8r2hlgJmK (LC68 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        // Задача 68: выровнять текст по ширине maxWidth.
        // Идея: жадно набираем в строку слова, пока влезает (минимум 1 пробел между словами).
        // Если в строке > 1 слова: лишние пробелы extra = maxWidth - длина слов
        // делим поровну на слоты (cnt-1), остаток отдаём левым слотам (+1 каждому).
        // Последняя строка (или строка из одного слова) — по левому краю,
        // одинарные пробелы, хвост добиваем пробелами справа.
        // Сложность: O(S) по символам, S — суммарная длина всех слов; O(n) на строку.
        List<String> res = new ArrayList<>();
        int n = words.length, i = 0;
        while (i < n) {
            int lineLen = words[i].length(); // в строке уже одно слово
            int end = i + 1;
            // жадная упаковка: слово + 1 пробел должны влезть
            while (end < n && lineLen + 1 + words[end].length() <= maxWidth) {
                lineLen += 1 + words[end].length();
                end++;
            }
            int cnt = end - i; // сколько слов в строке
            StringBuilder sb = new StringBuilder();
            if (end == n || cnt == 1) {
                // последняя строка или одиночное слово: только слева
                sb.append(words[i]);
                for (int j = i + 1; j < end; j++) sb.append(' ').append(words[j]);
                for (int k = sb.length(); k < maxWidth; k++) sb.append(' ');
            } else {
                int slots = cnt - 1;          // сколько промежутков
                int extra = maxWidth - lineLen; // всего лишних пробелов
                int base = extra / slots;
                int rem = extra % slots;
                for (int j = i; j < end - 1; j++) {
                    sb.append(words[j]);
                    int sp = base + (j - i < rem ? 1 : 0); // левым слотам лишний пробел
                    for (int k = 0; k < sp; k++) sb.append(' ');
                }
                sb.append(words[end - 1]);
            }
            res.add(sb.toString());
            i = end;
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический greedy: набираем максимум слов в строку, затем равномерно распределяем лишние пробелы (остаток — левым слотам), последняя строка выравнивается по левому краю. Сложность O(S) по общему числу символов, где S — суммарная длина слов. Метод — стандартный для этой задачи, без подглядываний; проверил логику на примерах LeetCode («This is an example…» и «What must we do…»).
 */
