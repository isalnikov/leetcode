/*
 * Alternative solution by qwen4-multilingual (LeetCode 334. increasing-triplet-subsequence).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56ecad90ffehD0YYy7ewigauM (LC334 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    public boolean increasingTriplet(int[] nums) {
        // Задача: найти в массиве три индекса i < j < k, где nums[i] < nums[j] < nums[k].
        //
        // Жадный подход: держим две переменные.
        //   first  — минимальное значение, встреченное до текущей позиции
        //            (потенциальное начало тройки);
        //   second — минимальное «значение конца» растущей пары (начало < конец),
        //            то есть наименьший возможный второй элемент тройки.
        //
        // Ключевая идея: если текущий x > second, то уже зафиксирована пара
        // (first < second), и по построению first < second < x — тройка найдена.
        // Иначе обновляем: x больше first, но не больше second — ставим новый
        // «конец пары»; x <= first — потенциально лучшее начало тройки.
        //
        // Сложность: время O(n), память O(1).
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int x : nums) {
            if (x > second) {
                // Нашли третий элемент растущей пары -> есть тройка.
                return true;
            } else if (x > first) {
                // x больше начала, но меньше конца — делаем x новым «концом».
                second = x;
            } else {
                // x не больше first — Potential лучшее начало тройки.
                first = x;
            }
        }

        return false;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Классический жадный приём «две переменные» для задачи про возрастающую triplet-подпоследовательность: `first` — минимальное начало, `second` — минимальный конец растущей пары.
 * - Проход один, на каждом элементе 1–2 сравнения; если `x > second`, тройка гарантирована (`first < second < x`) — сразу `true`.
 * - Сложность: время **O(n)**, память **O(1)** — соответствует ограничениям (до 10⁵).
 * - Метод известный (стандартный паттерн «поиск тройки за один проход»), без подглядываний — вывод по инварианту «минимальный конец пары» строится по мере обхода.
 * - Примеры: `[1,2,3,4,5]` → `true`; `[5,4,3,2,1]` → `false`; `[1,2,-2,3,4]` → `true` (пара `1<2`, затем `3` или `4` завершает тройку).
 */
