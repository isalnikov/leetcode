/*
 * Alternative solution by qwen4-multilingual (LeetCode 165. compare-version-numbers).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77ae1c84ffeAN1rksGJxnM4D7 (LC165 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public int compareVersion(String version1, String version2) {
        // Задача: сравнить две версии вида "1.01" (сегменты — числа).
        // Идея: режем обе строки по "\\." и сравниваем сегменты как числа
        // слева направо до конца более длинной версии; отсутствующий
        // сегмент считаем нулём (дополнение справа). Инсайт: сравнение
        // "число vs число" сводится к обычному сравнению int.
        String[] a = version1.split("\\.");
        String[] b = version2.split("\\.");
        int n = Math.max(a.length, b.length);
        for (int i = 0; i < n; i++) {
            int x = i < a.length ? Integer.parseInt(a[i]) : 0;
            int y = i < b.length ? Integer.parseInt(b[i]) : 0;
            if (x != y) {
                return x > y ? 1 : -1;
            }
        }
        return 0; // все сегменты совпали
        // Сложность: время O(n), где n — длина строк;
        // доп. память O(1) (массивы от split не считаем).
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: `split("\\.")`, затем посегментное сравнение как `int` до максимума длин; недостающие сегменты = 0.
 * - Сложность: время O(n), вспомогательная память O(1) (без учёта массивов `split`).
 * - Приём — стандартный для LeetCode 165, я его знаю; без подглядывания в решения.
 * - Знаю более «чистый» O(1)-по-памяти вариант (ручной двухуказательный обход с пропуском ведущих нулей), но по условию использовал именно split.
 */
