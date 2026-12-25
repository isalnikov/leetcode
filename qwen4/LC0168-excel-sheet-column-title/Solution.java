/*
 * Alternative solution by qwen4-multilingual (LeetCode 168. excel-sheet-column-title).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77a76f49ffeOu74ic9ahuOLEh (LC168 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public String convertToTitle(int columnNumber) {
        // Задача: число столбца Excel → заголовок (1→"A", 28→"AB", 701→"ZY").
        // Идея: это биункарная (биективная) система счисления с основанием 26,
        // где цифры идут от 1 до 26, а не от 0 до 25. Поэтому перед каждым
        // извлечением разряда делаем columnNumber--, чтобы получить остаток
        // в диапазоне 0..25, а затем делим на 26.
        StringBuilder sb = new StringBuilder();
        while (columnNumber > 0) {
            columnNumber--;                          // сдвиг к базе 0..25
            sb.append((char) ('A' + columnNumber % 26));
            columnNumber /= 26;
        }
        // Разряды строились от младшего к старшему — разворачиваем.
        return sb.reverse().toString();
        // Сложность: время O(log₂₆ n) ≈ O(log n), память O(log n).
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Резюме:
 * - Классический приём биъективной системы счисления: на каждом шаге `columnNumber--`, берём остаток от 26, делим на 26.
 * - Строим символы от младшего разряда к старшему и разворачиваем `StringBuilder`.
 * - Сложность по времени O(log n) (при n ≤ 2³¹-1 не более ~7 итераций), память O(log n).
 * - Teknikа известная, общепринятое решение; без подглядываний.
 */
