/*
 * Alternative solution by qwen4-multilingual (LeetCode 133. clone-graph).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7846d890ffe2mM7MeyEHSQggc (LC133 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

// Задача 133: Clone Graph — вернуть глубокую копию связного неориентированного графа.
// Node: { int val; List<Node> neighbors; }
//
// Идея: обход в глубину (или в ширину) с HashMap<Node, Node> visited:
// для каждой посещённой вершины создаём её клон ровно один раз и кладём в карту;
// затем рекурсивно копируем список соседей, беря клонов из карты.
// Ключевое озарение: карта visited одновременно защищает от циклов
// и гарантирует, что рёбра ссылаются на уже склонированные узлы.
//
// Сложность: время O(V + E) — каждая вершина и ребро обрабатываются один раз;
// память O(V) — карта и стек рекурсии.

class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) return null;
        Map<Node, Node> visited = new HashMap<>();
        return dfs(node, visited);
    }

    private Node dfs(Node node, Map<Node, Node> visited) {
        Node clone = visited.get(node);
        if (clone != null) return clone; // уже склонирован (или цикл в графе)
        clone = new Node();
        clone.val = node.val;
        clone.neighbors = new ArrayList<>();
        visited.put(node, clone); // кладём ДО обхода соседей — защита от циклов
        for (Node nb : node.neighbors) {
            clone.neighbors.add(dfs(nb, visited));
        }
        return clone;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: DFS с HashMap<Node, Node> от исходной вершины; клон создаётся один раз и кладётся в карту до рекурсии по соседям.
 * - Карта сразу решает две проблемы: дедупликацию clones и зацикливание в неориентированном графе.
 * - Сложность: время O(V + E), память O(V).
 * - Это стандартный/известный приём для задачи 133; без подглядываний — каноническое решение.
 * - Обработка `node == null` учтена.
 */
