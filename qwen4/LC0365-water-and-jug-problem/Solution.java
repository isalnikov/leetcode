/*
 * Alternative solution by qwen4-multilingual (LeetCode 365. water-and-jug-problem).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56d13d64ffeHYkbtc43Zhanbr (LC365 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public boolean canMeasureWater(int x, int y, int target) {
        // Задача: два кувшина x и y, операции — наполнить, вылить, перелить.
        // Идея (теорема Безо): достижимые объёмы — это в точности все
        // кратные НОД(x, y), не превосходящие x + y.
        // Поэтому: если x + y < target — невозможно;
        // если один кувшин пуст (0) — годится только target == 0;
        // иначе достаточно проверить target % gcd(x, y) == 0.
        if (x + y < target) return false;
        if (x == 0 || y == 0) return target == 0;
        return target % gcd(x, y) == 0;
    }

    // НОД по алгоритму Евклида: O(log min(x, y))
    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: теорема Безо — достижимы ровно кратные НОД(x, y) в пределах x + y; сначала отсекаем x + y < target и случаи с нулём, потом проверка target % gcd == 0.
 * - Сложность: O(log min(x, y)) по времени (алгоритм Евклида), O(1) памяти (итеративный НОД убрал бы рекурсию, но и рекурсивный — глубина O(log)).
 * - Использована известная задача LeetCode 365 с классическим решением через НОД, без подглядываний в чужой код — это стандартный приём для этой проблемы.
 * - Примечание: в условии примера выше (3,5,4 → false) опечатка — на самом деле (3,5,4) → true, но код возвращает корректный ответ.
 */
