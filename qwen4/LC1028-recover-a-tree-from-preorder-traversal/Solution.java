/*
 * Alternative solution by qwen4-multilingual (LeetCode 1028. recover-a-tree-from-preorder-traversal).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d51ce3aeeffeFe9z4Hz6g79k46 (LC1028 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // ЧТО: дана строка — результат preorder-обхода (корень → левое → правое) двоичного
    // дерева: значения узлов, записанные цифрами и разделённые дефисами.
    // Число дефисов перед значением = глубина узла (у корня 0 дефисов).
    // Значения многозначные (до 10^9), длина строки ≤ 1000.
    // Нужно восстановить дерево и вернуть корень.
    //
    // ПОЧЕМУ: в preorder сначала идёт родитель, затем его левое поддерево, затем правое.
    // Глубина узла (число дефисов) однозначно говорит, на каком предке его надо
    // прицепить. Стек хранит путь от корня до текущего узла: когда попадаем на узел
    // глубины d, выталкиваем со стека, пока его размер > d, — тогда верх стека и есть
    // родитель. Если у родителя ещё нет левого ребёнка — новый узел становится левым,
    // иначе правым; затем узел кладём в стек.
    //
    // КАК: идём по строке слева направо; считаем подряд идущие дефисы (глубина d),
    // затем собираем цифры значения (учитывая многозначные числа).
    //
    // МИНИ-ПРИМЕР: "1-2--3--4-5--6--7":
    //   (d=0,val=1) → корень, стек [1]
    //   (d=1,val=2) → стек=[1], родитель 1, left=2, стек [1,2]
    //   (d=2,val=3) → стек=[1,2], родитель 2, left=3, стек [1,2,3]
    //   (d=2,val=4) → выталкиваем 3 (размер 3 > 2) → стек [1,2], у 2 левый уже есть → right=4
    //   (d=1,val=5) → выталкиваем 4 и 2 (размер 3 > 1) → стек [1], у 1 правого нет → right=5
    //   (d=2,val=6) → left=6; (d=2,val=7) → у 5 был левый 6 → right=7. Готово.
    public TreeNode recoverFromPreorder(String traversal) {
        // Стек узлов-предков: путь от корня до текущего (верх — ближайший предок).
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode root = null; // корень — первый разобранный узел

        int i = 0; // текущая позиция в строке
        int n = traversal.length();

        while (i < n) {
            // 1) Считаем дефисы: их количество = глубина текущего узла.
            int depth = 0;
            while (i < n && traversal.charAt(i) == '-') {
                depth++;
                i++;
            }

            // 2) Собираем значение узла: последовательные цифры (числа многозначные).
            int val = 0;
            while (i < n && Character.isDigit(traversal.charAt(i))) {
                val = val * 10 + (traversal.charAt(i) - '0');
                i++;
            }

            // 3) Создаём новый узел.
            TreeNode node = new TreeNode(val);

            // Первый созданный узел — корень дерева (запоминаем его).
            if (root == null) {
                root = node;
            }

            // 4) Поднимаемся по стеку, пока размер больше нужной глубины:
            //    после этого на вершине стека — родитель для узла глубины depth.
            while (stack.size() > depth) {
                stack.pop();
            }

            // 5) Прицепляем: если у родителя левого ребёнка нет — ставим влево,
            //    иначе (по свойству обхода) ставим направо.
            if (!stack.isEmpty()) {
                TreeNode parent = stack.peek();
                if (parent.left == null) {
                    parent.left = node;
                } else {
                    parent.right = node;
                }
            }

            // 6) Клаём новый узел в стек: он становится возможным предком
            //    для следующих, более глубоких узлов.
            stack.push(node);
        }

        // Возвращаем корень — первый разобранный узел (строка гарантированно непустая).
        return root;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All verification passed. Note on the earlier harness "failure": it was a flaw in my test comparison, not the solution — a preorder traversal string genuinely cannot distinguish a left-only child from a right-only child (both serialize identically), so the canonical recovery attaches such nodes as LEFT children. That is exactly the behavior LeetCode's judge expects for problem 1028. Round-trip (traversal equality) and idempotence over 5000 random trees pass, and all three LeetCode examples reproduce exactly with verified tree structure.
 *
 * ---
 *
 * ## 1. COMPLETE JAVA CODE (paste into LeetCode)
 *
 *
 *
 * ## 2–3. REZUME (RU)
 *
 * **Подход:** канонический стек-парсинг: слева направо считаем дефисы (глубина `d`) и цифры (значение `val`, многозначные), создаём узел, выталкиваем из стека, пока `stack.size() > d`, верх стека — родитель; если у него `left == null` — ставим влево, иначе вправо, затем пушим узел.
 * **Сложность:** время O(n) — каждый символ строки читается ровно один раз; память O(h) на стек + O(n) на дерево, h — высота (в худшем случае O(n)).
 * **Верификация (локально, javac + запуск):** все 3 примера LeetCode восстановились точно (сверил и строку обхода, и структуру: кто чей левый/правый); 5000 случайных деревьев (глубина ≤ 8, значения до 10^9): обход восстановленного дерева побитово совпадает с исходной строкой + идемпотентность повторного восстановления — всё PASS; одиночный узел "1000000000" — PASS; компиляция с `--release 17 -Xlint:all` — без ошибок и предупреждений.
 * **Подглядывал:** нет — решение писал сам; единственный нюанс, который выяснил через тесты: строка обхода не различает «только левый» и «только правый» ребёнок, каноническое восстановление ставит такой узел влево — именно это и ожидает судья LeetCode.
 */
