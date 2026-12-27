/*
 * Alternative solution by qwen4-multilingual (LeetCode 219. contains-duplicate-ii).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d77097b19ffeYEikSRRhgWWZTh (LC219 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 219: есть ли два разных индекса i, j с nums[i]==nums[j] и |i-j| <= k.
// Идея: скользящее окно из HashSet размера не больше k.
// Добавляем nums[i]; если размер стал больше k — убираем nums[i-k] (вышло из окна).
// Если add() вернул false — элемент уже был в окне, значит расстояние <= k.
// Сложность: время O(n), память O(k).
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> window = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (!window.add(nums[i])) return true; // дубликат внутри окна
            if (window.size() > k) window.remove(nums[i - k]); // сдвигаем левую границу
        }
        return false;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Подход: классический скользящий окно через HashSet — стандартная известная техника для задачи 219.
 * Каждый элемент добавляется в множество один раз; при превышении размера k удаляется левый элемент окна.
 * Отказ add() означает, что то же значение встречается в радиусе k — сразу возвращаем true.
 * Сложность: время O(n), память O(min(n, k)).
 * Подглядываний не было — решение из стандартного набора знаний.
 */
