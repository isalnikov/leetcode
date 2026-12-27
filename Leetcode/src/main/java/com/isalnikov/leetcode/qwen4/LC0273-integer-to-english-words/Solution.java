/*
 * Alternative solution by qwen4-multilingual (LeetCode 273. integer-to-english-words).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7668e5f5ffeJ7Zpz3h4M1CEzZ (LC273 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// LeetCode 273. Integer to English Words (Hard).
// Идея: число режем на группы по 3 цифры (единицы, тысячи, миллионы, миллиарды).
// Хелпер three() переводит одну группу (1..999) в слова; к группе добавляется
// её «тема» (Thousand/Million/Billion). Группы идём от младших к старшим и
// приписываем каждую новую часть СПЕРЕДИ результата — так порядок слов верный.
// Склейка строго через один пробел => без двойных/хвостовых пробелов.
// Сложность: время O(1) (число <= 2^31-1, максимум 4 группы), память O(1).
class Solution {
    private static final String[] BELOW_20 = {"", "One", "Two", "Three", "Four", "Five",
            "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen",
            "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    private static final String[] TENS = {"", "Ten", "Twenty", "Thirty", "Forty",
            "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    private static final String[] THEMES = {"", "Thousand", "Million", "Billion"};

    public String numberToWords(int num) {
        if (num == 0) return "Zero";
        String result = "";
        int themeIdx = 0; // индекс темы: 0 - единицы, 1 - тысячи, 2 - миллионы, 3 - миллиарды
        while (num > 0) {
            int group = num % 1000; // младшая группа из трёх цифр
            if (group > 0) {
                String part = three(group);
                if (themeIdx > 0) part += " " + THEMES[themeIdx];
                // идём от младших к старшим, поэтому новую часть ставим спереди
                result = result.isEmpty() ? part : part + " " + result;
            }
            num /= 1000;
            themeIdx++;
        }
        return result;
    }

    // Перевод числа 1..999 в слова: <сотня> Hundred [<остаток 1..99>]
    private String three(int num) {
        if (num < 20) return BELOW_20[num];
        if (num < 100) {
            return TENS[num / 10] + (num % 10 > 0 ? " " + BELOW_20[num % 10] : "");
        }
        return BELOW_20[num / 100] + " Hundred" + (num % 100 > 0 ? " " + three(num % 100) : "");
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Код проверен локально: все примеры из условия совпадают, включая 1234567891 и максимум 2147483647; на диапазоне 0..200000 нет двойных и хвостовых пробелов.
 *
 *
 *
 * **Резюме:** Классический подход с группами по три цифры: цикл берёт `num % 1000`, хелпер `three()` собирает слова группы (менее 20 — таблица, десятки — таблица, сотни — рекурсия), тема (Thousand/Million/Billion) приклеивается к непустой группе. Группы обрабатываются от младших к старшим и добавляются в начало строки — так гарантируются правильный порядок слов, одинарные пробелы и отсутствие хвостового пробела. Сложность по времени и памяти — O(1) (число не превышает 2^31−1, т.е. максимум 4 группы). Приём общеизвестный, без подглядываний; решение прогнал локально на всех примерах и перебором 0..200000 на пробелы.
 */
