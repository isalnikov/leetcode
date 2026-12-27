/*
 * Alternative solution by qwen4-multilingual (LeetCode 217. contains-duplicate).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d770e6a07ffeutBrglKNRBXWMt (LC217 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 217: Contains Duplicate (Easy).
// Дан массив nums; вернуть true, если какое-то значение встречается
// хотя бы дважды, иначе false.
// Идея: идём по массиву и пробуем добавить элемент в HashSet.
// add() вернёт false, если элемент уже есть — значит дубликат найден.
// Сложность: время O(n), память O(n) — классический хеш-подход.
class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            if (!seen.add(x)) { // добавилось? нет → дубликат
                return true;
            }
        }
        return false;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Кратко (RU):**
 * - Подход: HashSet — добавляем элементы, при `add() == false` сразу возвращаем `true` (дубликат найден на первом повторе).
 * - Сложность: время O(n), память O(n) — оптимально для этой задачи.
 * - Метод известный (стандартный хеш-сет идиом), без подглядываний — типовой паттерн для задачи.
 */
