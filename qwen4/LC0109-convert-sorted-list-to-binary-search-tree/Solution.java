/*
 * Alternative solution by qwen4-multilingual (LeetCode 109. convert-sorted-list-to-binary-search-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7867e7d7ffeVFPIxT0TPtgjzK (LC109 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 109: отсортированный (по возрастанию) односвязный список
    // нужно преобразовать в высокосбалансированное BST.
    //
    // Идея: в отсортированном массиве элемент в середине — идеальный
    // корень: левая половина даёт левое поддерево, правая — правое.
    // Рекурсивно применяем ту же идею. Список конвертируем в массив
    // и работаем индексами [l, r]: так нет мутаций указателей и
    // лишнего прохода (сложнее, чем slow/fast, но надёжнее по памяти
    // и времени; при O(n) на конверсию общая асимптотика та же).
    //
    // Сложность: время O(n) (каждый узел посещается O(1) раз),
    // память O(n) на массив + O(log n) стек рекурсии.
    private int[] a;

    public TreeNode sortedListToBST(ListNode head) {
        if (head == null) return null;
        // Конвертируем список в массив.
        int n = 0;
        for (ListNode p = head; p != null; p = p.next) n++;
        a = new int[n];
        int i = 0;
        for (ListNode p = head; p != null; p = p.next) a[i++] = p.val;
        return build(0, n - 1);
    }

    // Строим BST по подотрезку [l, r]; середина = корень (срез
    // всегда не пуст, т.к. l <= r).
    private TreeNode build(int l, int r) {
        if (l > r) return null;
        int mid = l + (r - l) / 2; // без переполнения
        TreeNode node = new TreeNode(a[mid]);
        node.left = build(l, mid - 1);
        node.right = build(mid + 1, r);
        return node;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Known approach: convert the list to an array and recursively build a height-balanced BST by taking the middle as root (classic "array → BST" technique). Time O(n), memory O(n) for the array plus O(log n) recursion stack. No peeking; standard solution written from scratch. The slow/fast pointer variant would avoid the array but requires careful list splitting; the array version is simpler and equally optimal in complexity.
 */
