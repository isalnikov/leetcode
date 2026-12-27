/*
 * Alternative solution by qwen4-multilingual (LeetCode 380. insert-delete-getrandom-o1).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56bc7fa8ffeyK3kJGIGbqfEHG (LC380 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача: RandomizedSet — множество с операциями insert, remove, getRandom
// за O(1) в среднем.
//
// Идея: ArrayList (быстрый доступ по индексу для getRandom) +
// HashMap (значение -> его индекс в списке) для удаления O(1).
//
// Ключевой трюк — swap-remove: при удалении элемент i заменяется
// последним элементом списка, и индекс перемещённого элемента
// ОБЯЗАТЕЛЬНО обновляется в карте, затем «хвост» списка отрезается.
//
// Сложность: insert/remove/getRandom — O(1) в среднем;
// память — O(n).
class RandomizedSet {

    // Значения: доступ к случайному элементу за O(1)
    private List<Integer> nums;
    // Карта: значение -> его индекс в nums
    private Map<Integer, Integer> idx;
    private Random random;

    public RandomizedSet() {
        nums = new ArrayList<>();
        idx = new HashMap<>();
        random = new Random();
    }

    // Добавить элемент; true — если добавлен (ранее не было)
    public boolean insert(int val) {
        if (idx.containsKey(val)) return false;
        idx.put(val, nums.size()); // запоминаем позицию
        nums.add(val);
        return true;
    }

    // Удалить элемент; true — если удалён (он был в множестве)
    public boolean remove(int val) {
        if (!idx.containsKey(val)) return false;
        int i = idx.get(val);              // позиция удаляемого
        int last = nums.get(nums.size() - 1); // последний элемент
        nums.set(i, last);                 // ставим его на место удаляемого
        idx.put(last, i);                  // ВАЖНО: обновляем индекс перемещённого
        nums.remove(nums.size() - 1);      // отрезаем «хвост»
        idx.remove(val);
        return true;
    }

    // Случайный элемент, равномерно, за O(1)
    public int getRandom() {
        return nums.get(random.nextInt(nums.size()));
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классическая связка `ArrayList` + `HashMap<Integer,Integer>` (значение → индекс) со swap-remove при удалении.
 * - `insert`/`remove` — O(1) в среднем, `getRandom` — O(1) (доступ по случайному индексу), память O(n).
 * - Критичная деталь: после переноса последнего элемента на его место в карте обновляется индекс перемещённого значения.
 * - Technique known — стандартное решение LeetCode 380; без подглядывания, из памяти.
 */
