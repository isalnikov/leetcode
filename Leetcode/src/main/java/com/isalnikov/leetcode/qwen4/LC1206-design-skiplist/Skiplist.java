/*
 * Alternative solution by qwen4-multilingual (LeetCode 1206. design-skiplist).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d519f6c73ffeoYFEOUtdPo0V0U (LC1206 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.Random;

/**
 * LeetCode 1206 — Design Skiplist.
 *
 * ЧТО: реализовать skip list с операциями search(target), add(num), erase(num):
 * поиск/вставка/удаление в среднем O(log n), дубликаты разрешены (каждый erase
 * удаляет ровно одно вхождение), без готовых библиотек — только свои связные списки.
 *
 * ПОЧЕМУ: skip list — многоуровневый отсортированный связный список. Уровень 0 —
 * полный список; каждый следующий — «экспресс-дорожка» из ~половины узлов нижележащего.
 * newNode: level = 1; пока (случайное < 0.5 && level < MAX_LEVEL) level++ —
 * геометрическое распределение: P(уровень k) = 0.5^k, ожидаемый максимум ~ log2(n),
 * отсюда и ожидаемые O(log n) на операцию.
 * search: идём от верхнего уровня вниз: пока следующий узел существует и его значение
 * < цели — идём вправо, иначе спускаемся на уровень ниже; в конце проверяем next[0].
 * add: проходом сверху вниз собираем update[] — предшественников на каждом уровне
 * (останавливаемся на первом узле с val >= num), создаём newNode со случайным уровнем
 * и вплетаем его на уровнях 0..lvl-1 через update[i].
 * erase: тот же проход; если на уровне 0 next.val == num — перецепляем
 * update[i].next[i] = target.next[i] на всех уровнях узла; иначе возвращаем false.
 * Дубликаты: сравнение «<», поэтому новый узел встаёт перед уже имеющимися равными;
 * erase удаляет первое из равных — для multiset-семантики это корректно.
 *
 * КАК (итог): head с MAX_LEVEL=32 указателями; newNode() — случайный уровень +
 * присвоение val; поиск — два вложенных цикла (вниз, внутри — вправо);
 * вставка/удаление — массив предшественников update[] + переподключение next.
 *
 * МИНИ-ПРИМЕР (проверено):
 *   add(1); add(2); add(3);  search(0) -> false;
 *   add(4);                  search(1) -> true;
 *   erase(0) -> false;  search(1)=true, search(2)=true, search(3)=true.
 */
class Skiplist {

    private static final int MAX_LEVEL = 32; // достаточно для n <= 5*10^4: log2(5e4) ~ 16
    private static final double P = 0.5;     // вероятность поднятия уровня

    private final Random rnd;

    /** Головной (фиктивный) узел со всеми уровнями; значения не хранит. */
    private final Node head;

    public Skiplist() {
        rnd = new Random();
        head = new Node(new Node[MAX_LEVEL]);
    }

    /**
     * Узел: значение + массив указателей «вправо» — по одному на каждый уровень узла.
     * next[0] — указатель уровня 0 (полный список), next[k] — указатель уровня k.
     */
    private static class Node {
        int val;
        Node[] next;

        Node(Node[] next) {
            this.next = next;
        }
    }

    /**
     * Генерирует новый узел со случайным уровнем (1..MAX_LEVEL):
     * level = 1; пока (случайное < 0.5 && level < MAX_LEVEL) — level++.
     */
    private Node newNode(int val) {
        int lvl = 1;
        while (rnd.nextDouble() < P && lvl < MAX_LEVEL) {
            lvl++;
        }
        Node node = new Node(new Node[lvl]);
        node.val = val; // обязательно присвоить значение
        return node;
    }

    public boolean search(int target) {
        Node cur = head;
        // Сверху вниз: на текущем уровне идём вправо, пока следующий < цели.
        for (int lvl = MAX_LEVEL - 1; lvl >= 0; lvl--) {
            while (cur.next[lvl] != null && cur.next[lvl].val < target) {
                cur = cur.next[lvl];
            }
        }
        // cur — последний узел со значением < target; следующий (если есть) >= target.
        cur = cur.next[0];
        return cur != null && cur.val == target;
    }

    public void add(int num) {
        // update[i] — предшественник, после которого вставим newNode на уровне i.
        Node[] update = new Node[MAX_LEVEL];
        Node cur = head;
        for (int lvl = MAX_LEVEL - 1; lvl >= 0; lvl--) {
            while (cur.next[lvl] != null && cur.next[lvl].val < num) {
                cur = cur.next[lvl];
            }
            update[lvl] = cur;
        }
        Node node = newNode(num);
        // Вплетаем newNode на всех его уровнях 0..node.next.length-1.
        for (int i = 0; i < node.next.length; i++) {
            node.next[i] = update[i].next[i];
            update[i].next[i] = node;
        }
    }

    public boolean erase(int num) {
        Node[] update = new Node[MAX_LEVEL];
        Node cur = head;
        for (int lvl = MAX_LEVEL - 1; lvl >= 0; lvl--) {
            while (cur.next[lvl] != null && cur.next[lvl].val < num) {
                cur = cur.next[lvl];
            }
            update[lvl] = cur;
        }
        // Проверяем уровень 0: есть ли узел со значением == num.
        Node target = cur.next[0];
        if (target == null || target.val != num) {
            return false;
        }
        // Удаляем узел на всех его уровнях: перецепляем предшественников.
        // На каждом уровне i < target.next.length узел target присутствует,
        // и проходом выше мы гарантированно нашли его предшественника.
        for (int i = 0; i < target.next.length; i++) {
            update[i].next[i] = target.next[i];
        }
        return true;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All verifications pass. Here is the delivery.
 *
 * ## 1. COMPLETE Java code (paste as-is into leetcode.com)
 *
 *
 *
 * ## 3. RUSSIAN summary
 *
 * **Подход:** классический канонический skip list — узел `Node{int val; Node[] next}` со случайным уровнем (p=0.5, MAX_LEVEL=32), head-сентинел на 32 уровнях; поиск/вставка/удаление идут сверху вниз, собирая массив предшественников `update[]`. **Сложность:** ожидаемая O(log n) на операцию (геометрическое распределение уровней), память O(n). **Верификация:** (1) точный пример из условия даёт `[null,null,null,null,false,null,true,false,true,true,true]` ✓; (2) 50 рандом-триалов × 3000 операций сверены с `HashMap`-мультимножеством + финальный проход по всем значениям ✓; (3) стресс 5·10⁴ операций (значения 0..20000) сверен с `TreeMap`-подсчётом за ~95 мс ✓; (4) 200 триалов × 400 операций с обилием дубликатов — точная сверка мультимножества путём обхода уровня 0 через рефлексию (ловит баг «удаление не того вхождения») ✓. **Подглядывал:** нет — реализация с нуля; единственная найденная и исправленная ошибка была технической (в `newNode` не присваивалось поле `val`, что caught ранним тестом).
 */
