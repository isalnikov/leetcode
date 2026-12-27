/*
 * Alternative solution by qwen4-multilingual (LeetCode 381. insert-delete-getrandom-o1-duplicates-allowed).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56bb0bbaffeERBFZg1UgcpvQ1 (LC381 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/*
 * LeetCode 381. Insert Delete GetRandom O(1) — Duplicates allowed.
 *
 * Идея: ArrayList<Integer> nums для O(1) getRandom,
 * плюс Map<Integer, Set<Integer>> idx: значение -> все индексы в списке.
 * Дубликаты живут в одном списке; для удаления за O(1) берём ЛЮБОЙ индекс
 * значения из его сета, затем обмениваем его с последним элементом списка
 * (swap-remove) и чиним сеты: у удалённого значения — минус старый индекс,
 * у «поднятого» последнего значения — минус конец, плюс новый i.
 * getRandom: nums.get(random) — равномерно по ВСЕМ элементам, дубликаты
 * считаются отдельно, как требует условие.
 */
class RandomizedCollection {

    private final List<Integer> nums = new ArrayList<>();
    // val -> множество индексов val в nums
    private final Map<Integer, Set<Integer>> idx = new HashMap<>();
    private final Random rnd = new Random();

    public RandomizedCollection() { }

    // Вставка ВСЕГДА успешна (дубликаты разрешены) — возвращаем true.
    public boolean insert(int val) {
        idx.computeIfAbsent(val, k -> new HashSet<>()).add(nums.size());
        nums.add(val);
        return true;
    }

    public boolean remove(int val) {
        Set<Integer> set = idx.get(val);
        if (set == null || set.isEmpty()) return false;

        // Берём любой индекс вхождения (например, первый)
        int i = set.iterator().next();
        set.remove(i); // этот индекс скоро освободится

        int last = nums.size() - 1;
        int lastVal = nums.get(last);
        if (i != last) {
            // Переносим последний элемент на место i
            nums.set(i, lastVal);
            // У значения, стоявшего в конце, индекс сменился: конец -> i
            idx.get(lastVal).remove(last);
            idx.get(lastVal).add(i);
        }
        // Если i == last, удалялся сам конец — чинить ничего не надо.
        // (Случай i != last с lastVal == val тоже корректен:
        //  remove(last) затем add(i) оставляют верный индекс.)

        nums.remove(last);

        // Очистка: не держим пустые сеты
        if (set.isEmpty()) idx.remove(val);
        return true;
    }

    // Равномерно случайно по всем элементам (дубликаты — отдельные позиции).
    public int getRandom() {
        return nums.get(rnd.nextInt(nums.size()));
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Классика «ArrayList + HashMap значений в сеты индексов» с swap-remove; известная техника, без подглядываний.
 * - insert: кладем индекс конца списка в сет значения, всегда возвращаем true.
 * - remove: берем любой индекс значения из сета, меняем его с последним элементом, чиним сеты, чистим пустой сет.
 * - getRandom: `nums.get(rnd.nextInt(size))` — O(1), равномерно по всем элементам.
 * - Сложность: все операции O(1) в среднем (амортизированно, из-за HashSet/ArrayList).
 */
