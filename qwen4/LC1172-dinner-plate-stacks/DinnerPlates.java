/*
 * Alternative solution by qwen4-multilingual (LeetCode 1172. dinner-plate-stacks).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d51ae479fffeDwmHJ2JWUy2BhS (LC1172 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/*
 * Задача 1172 «Dinner Plate Stacks» (Hard, дизайн).
 *
 * ЧТО: бесконечный ряд стоп-блоков (стеков), каждый ёмкостью `capacity`.
 *  - push(val):              класть val в САМЫЙ ЛЕВЫЙ неполный стек
 *                            (создавая новые, если всех неполных нет);
 *  - pop():                  взять сверху САМОГО ПРАВОГО НЕПУСТОГО стека,
 *                            вернуть -1, если пусты все;
 *  - popAtStack(index):      взять сверху стека с данным индексом,
 *                            вернуть -1, если индекс пуст/не существует.
 *
 * ПОЧЕМУ такие структуры:
 *  - push требует «самого левого неполного» -> TreeSet `available` хранит
 *    индексы всех существующих стеков, где есть место (size < capacity);
 *    первый элемент TreeSet = самый левый неполный стек, поиск/вставка O(log n);
 *    когда стек заполняется — удаляем его индекс из `available`;
 *    новый стек создаём ТОЛЬКО когда `available` пуст (все существующие полны);
 *  - pop требует «самого правого непустого» -> если хвост `stacks` пуст,
 *    отрезаем пустые хвостовые стеки (и убираем их из `available`),
 *    затем берём из последнего стека; если он опустел — срезаем и его;
 *  - popAtStack(index) — прямой доступ к `stacks.get(index)` за O(1);
 *    освободившееся место возвращаем в `available`.
 *
 * КАК (инвариант): каждый существующий стек либо полон (его нет в
 * `available`), либо имеет место (его индекс в `available`); последний стек
 * `stacks` всегда непустой; `available` не содержит «висячих» индексов.
 *
 * МИНИ-ПРИМЕР (capacity=2):
 *  push 1 -> стеки [[1]],          available={}   (место есть? 1<2 -> {0});
 *  push 2 -> [[1,2]],              available={}   (стек0 полон);
 *  push 3 -> [[1,2],[3]],          available={1};
 *  push 4 -> [[1,2],[3,4]],        available={};
 *  push 5 -> [[1,2],[3,4],[5]],    available={2};
 *  popAtStack(0) -> 2, стек0=[1],  available={0,2};
 *  push 20 -> [[1,20],[3,4],[5]],  available={2}   (стек0 снова полон);
 *  push 21 -> [[1,20],[3,4],[5,21]], available={};
 *  popAtStack(0) -> 20;  popAtStack(2) -> 21;
 *  pop() -> 5, 4, 3, 1 (хвостовые пустые режутся), затем pop() -> -1.  ✓
 */
class DinnerPlates {
    private int capacity;                        // максимальный размер одного стека
    private List<ArrayDeque<Integer>> stacks;    // все существующие стеки, индекс = позиция в ряду
    private TreeSet<Integer> available;          // индексы стеков, где есть место (size < capacity)

    public DinnerPlates(int capacity) {
        this.capacity = capacity;
        this.stacks = new ArrayList<>();
        this.available = new TreeSet<>();
    }

    public void push(int val) {
        // Все существующие стеки полны (или стеков нет) — создаём новый.
        if (available.isEmpty()) {
            stacks.add(new ArrayDeque<>());
            available.add(stacks.size() - 1);
        }
        // Самый левый неполный стек — первый индекс TreeSet.
        int idx = available.first();
        ArrayDeque<Integer> s = stacks.get(idx);
        s.push(val);
        // Заполнили — убираем индекс из «доступных».
        if (s.size() == capacity) available.remove(idx);
    }

    public int pop() {
        // Отрезаем пустые хвостовые стеки: правый непустой теперь ближе к концу.
        while (!stacks.isEmpty() && stacks.get(stacks.size() - 1).isEmpty()) {
            int last = stacks.size() - 1;
            stacks.remove(last);
            available.remove(last);              // держим available без висячих индексов
        }
        if (stacks.isEmpty()) return -1;         // все стеки пусты
        int idx = stacks.size() - 1;             // самый правый (теперь непустой) стек
        ArrayDeque<Integer> s = stacks.get(idx);
        int val = s.pop();
        if (s.isEmpty()) {
            stacks.remove(stacks.size() - 1);    // стек опустел — срезаем хвост
            available.remove(idx);               // и из available (индекс мог быть там)
        } else {
            available.add(idx);                  // место освободилось — возвращаем индекс
        }
        return val;
    }

    public int popAtStack(int index) {
        // Индекс вне диапазона или стек пуст — по условию возвращаем -1.
        if (index < 0 || index >= stacks.size()) return -1;
        ArrayDeque<Integer> s = stacks.get(index);
        if (s.isEmpty()) return -1;
        int val = s.pop();
        available.add(index);                    // освободилось место — индекс снова «доступен»
        return val;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All tests pass. Final deliverable:
 *
 * **1. Java-код для вставки (класс `DinnerPlates`):**
 *
 *
 *
 * **2. Резюме (RU):**
 * - **Подход:** `ArrayList<ArrayDeque>` для стеков + `TreeSet available` с индексами неполных стеков; `available.first()` даёт самый левый неполный стек за O(log n), `pop()` отрезает пустые хвосты справа, `popAtStack` — прямой доступ.
 * - **Сложность:** все операции O(log n) (TreeSet); `pop()` амORTизированно O(log n) за счёт среза пустых хвостов; память O(n) по числу элементов.
 * - **Верификация:** скомпилировано локально (javac); пример из условия пройден ([2,20,21,5,4,3,1,-1] ✓); 30 сидов × 5000 случайных операций (включая отрицательные и выходящие за границы индексы) сверены с наивной моделью — расхождений нет; стресс 5 × 200 000 операций со случайными capacity до 20 000 — все совпало.
 * - **Подглядывал:** нет, задача решена по канонической схеме; по ходу поймал и исправил один баг (висячий индекс в `available` при срезке опустевшего последнего стека в `pop()`).
 */
