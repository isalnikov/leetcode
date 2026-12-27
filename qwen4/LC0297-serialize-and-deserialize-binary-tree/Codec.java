/*
 * Alternative solution by qwen4-multilingual (LeetCode 297. serialize-and-deserialize-binary-tree).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d578232bfffeaiDS4vHX0y6FLJ (LC297 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/**
 * Задача 297: Сериализация и десериализация бинарного дерева.
 *
 * Идея: обход в прямом порядке (preorder) с маркером "#" для пустых узлов.
 * Прямой обход + явные маркеры null делают структуру дерева
 * однозначно восстановимой: каждый узел «ест» ровно два следующих
 * токена (левое и правое поддерево), поэтому парсер рекурсивный
 * и общий указатель по массиву токенов гарантирует корректность.
 */
public class Codec {

    // Общий указатель по токенам — должен переживать рекурсию,
    // поэтому это поле экземпляра, а не локальная переменная.
    private int ptr;

    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        serializeHelper(root, sb);
        return sb.toString();
    }

    private void serializeHelper(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("#,");
            return;
        }
        sb.append(node.val).append(",");
        serializeHelper(node.left, sb);
        serializeHelper(node.right, sb);
    }

    public TreeNode deserialize(String data) {
        String[] parts = data.split(",");
        ptr = 0; // сбрасываем указатель перед разбором
        return deserializeHelper(parts);
    }

    private TreeNode deserializeHelper(String[] parts) {
        String tok = parts[ptr++];
        if (tok.equals("#")) return null;
        TreeNode node = new TreeNode(Integer.parseInt(tok));
        node.left = deserializeHelper(parts);
        node.right = deserializeHelper(parts);
        return node;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (по-русски):**
 * - Подход: сериализация preorder-обходом с маркером `#` для null-узлов; десериализация — рекурсивный разбор, где каждый узел потребляет два следующих токена.
 * - Ключевой момент: указатель `ptr` — поле экземпляра, сбрасывается в `deserialize`, чтобы он корректно разделялся между рекурсивными вызовами.
 * - Сложность: O(n) по времени на сериализацию и десериализацию, O(n) по памяти (вывод + стек рекурсии).
 * - Это известный стандартный приём (preorder + null-маркеры); без подглядываний, типичное решение LeetCode 297.
 */
