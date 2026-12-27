/*
 * Alternative solution by qwen4-multilingual (LeetCode 374. guess-number-higher-or-lower).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56c7c64bffeuVCkE7XvtQuhlB (LC374 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
/**
 * Задача LeetCode 374 "Guess Number Higher or Lower" (Easy).
 *
 * Комп задаёт число 1..n; guess(num) возвращает:
 *   -1, если num БОЛЬШЕ задуманного (нужно искать ниже),
 *   +1, если num МЕНЬШЕ задуманного (нужно искать выше),
 *    0, если угадал.
 *
 * Idea: классический бинарный поиск по монотонному предикату.
 * Ключевое наблюдение: guess(mid) <= 0  <=>  задуманное число <= mid,
 * то есть mid — допустимый кандидат, сжимаем правую границу: hi = mid.
 * Иначе (guess(mid) == 1) задуманное число > mid: lo = mid + 1.
 * When lo == hi, остаётся единственный кандидат — это ответ.
 *
 * Сложность: время O(log n) (n <= 10^7 — всего ~24 шага), память O(1).
 * Метод: стандартный бинарный поиск (шаблон "найти первую истину").
 */
public class Solution extends GuessGame {
    public int guessNumber(int n) {
        int lo = 1, hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2; // без переполнения
            if (guess(mid) <= 0) {
                // 0: угадали; -1: задуманное <= mid -> кандидат остаётся
                hi = mid;
            } else {
                // +1: задуманное > mid -> отбрасываем mid
                lo = mid + 1;
            }
        }
        return lo;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Компиляция проверена (с локальной заглушкой `GuessGame`, затем удалена).
 *
 *
 *
 * **Резюме:**
 * - Подход: бинарный поиск по диапазону [1, n] с инвариантом «ответ всегда в [lo, hi]»; при guess(mid) <= 0 (задуманное ≤ mid) сжимаем справа, иначе сдвигаем lo.
 * - Сложность: время O(log n) (~24 итерации при n = 10⁷), память O(1).
 * - Это известная техника (шаблон «найти первую истину»), ничего не подглядывал — решение стандартное.
 */
