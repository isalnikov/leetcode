/*
 * Alternative solution by qwen4-multilingual (LeetCode 87. scramble-string).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a0b2033ffebYKb1M8FjYS3If (LC87 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // LeetCode 87. "Scramble String" (Строка-перевертыш).
    // s2 — перевертыш s1, если s1 рекурсивно делится на две части,
    // каждую из которых можно перевертышить, возможно, поменяв их местами.
    //
    // Идея: рекурсия по точкам разреза k = 1..n-1:
    //   (s1[0,k) ~ s2[0,k)  AND s1[k,n) ~ s2[k,n))   — без перестановки
    //   OR
    //   (s1[0,k) ~ s2[n-k,n) AND s1[k,n) ~ s2[0,n-k)) — со «скрещенным» разрезом.
    //
    // Оптимизации:
    //  1) Мемоизация: HashMap по ключу s1 + "#" + s2, иначе экспоненциальный взрыв.
    //  2) Ранний отсев: если у s1 и s2 разные мультимножества букв — сразу false;
    //     равен ли mультимножество — быстрый O(n) тест вместо рекурсии.
    //
    // Сложность: O(n^4) по времени (O(n^3) подстрок * O(n) на работу в узле),
    // O(n^3) памяти под мемо; на практике с отсевом по буквам — заметно быстрее.
    // n <= 30, так что запас достаточный.

    private final HashMap<String, Boolean> memo = new HashMap<>();

    public boolean isScramble(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        if (s1.equals(s2)) return true;
        if (!sameChars(s1, s2)) return false; // разное количество букв -> сразу нет

        String key = s1 + "#" + s2;
        Boolean cached = memo.get(key);
        if (cached != null) return cached;

        int n = s1.length();
        for (int k = 1; k < n; k++) {
            // Разрез без перестановки частей
            if (isScramble(s1.substring(0, k), s2.substring(0, k))
                    && isScramble(s1.substring(k), s2.substring(k))) {
                memo.put(key, true);
                return true;
            }
            // Разрез со «скрещенным» сопоставлением (перестановка половин)
            if (isScramble(s1.substring(0, k), s2.substring(n - k))
                    && isScramble(s1.substring(k), s2.substring(0, n - k))) {
                memo.put(key, true);
                return true;
            }
        }
        memo.put(key, false);
        return false;
    }

    // Проверка равенства мультимножеств букв за O(n) — отсев без рекурсии
    private boolean sameChars(String a, String b) {
        int[] cnt = new int[26];
        for (int i = 0; i < a.length(); i++) {
            cnt[a.charAt(i) - 'a']++;
            cnt[b.charAt(i) - 'a']--;
        }
        for (int c : cnt) if (c != 0) return false;
        return true;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классический рекурсивный разбор по точкам разреза с двумя вариантами сопоставления половин (прямой и «скрещенный»).
 * - Мемоизация через HashMap по ключу `s1 + "#" + s2` убирает повторные вычисления подстрок.
 * - Дополнительный прунинг: сравнение мультимножеств букв (O(n)) отсекает заведомо отрицательные ветки ещё до рекурсии.
 * - Сложность: O(n⁴) время / O(n³) память в худшем случае; для n ≤ 30 — с большим запасом.
 * - Приём хорошо известный (стандартная мемоизированная рекурсия для scramble string), без подглядываний — выведено из формулировки.
 */
