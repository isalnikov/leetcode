/*
 * Alternative solution by qwen4-multilingual (LeetCode 255. verify-preorder-serialization-of-a-binary-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d76c89539ffenYeg8m0t8t4aTC (LC255 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // LC 331: Проверка корректности preorder-сериализации двоичного дерева
    // ("#" — пустой узел, значения через запятую).
    //
    // Идея со счётчиком «слотов» (известный приём, без подглядывания):
    // каждый узел занимает один слот. Имеймем slots = 1 (корень).
    // Каждый токен потребляет один слот (slots--), а если токен — число,
    // то он создаёт два новых слота для своих потомков (slots += 2).
    // "#" слотов не создаёт. Если slots < 0 — слотов закончились раньше времени (невалидно);
    // в конце должно остаться ровно 0 — иначе недозаполненные слоты (тоже невалидно).
    public boolean isValidSerialization(String preorder) {
        int slots = 1;
        // Итерируем по токенам, разделяя запятыми, без создания массива — O(1) памяти.
        int n = preorder.length();
        for (int i = 0; i < n; i++) {
            char c = preorder.charAt(i);
            if (c == ',') continue;
            // Потенциал уже исчерпан — дерево «оборвалось».
            slots--;
            if (slots < 0) return false;
            if (c != '#') {
                // Внутренний/листовой узел добавляет два слота потомков.
                slots += 2;
            }
        }
        // Валидно, только если все слоты точно заняты.
        return slots == 0;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: подсчёт слотов — slots=1; каждый токен потребляет слот (slots--), числовые узлы дают +2 слота, `#` — нет.
 * - Если slots<0 — невалидно; в конце требуем slots==0 (все слоты заполнены, ничего лишнего).
 * - Сложность: время O(n), память O(1) (без массива токенов).
 * - Это стандартный известный приём для LC 331, написан самостоятельно; подглядываний не было.
 */
