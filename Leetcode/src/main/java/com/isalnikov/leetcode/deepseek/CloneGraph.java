/**
 * LeetCode 133 — Clone Graph (Medium).
 * https://leetcode.com/problems/clone-graph/
 * Accepted (Java). Арбитр: qwen4 (локальная HashMap — устойчиво к переиспользованию объекта).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CloneGraph {

    static class Node {
        int val;
        List<Node> neighbors;
        Node() { val = 0; neighbors = new ArrayList<>(); }
        Node(int v) { val = v; neighbors = new ArrayList<>(); }
    }

    /**
     * Задача: глубокая копия связного неориентированного графа.
     *
     * Инсайт: DFS + HashMap<Node,Node> (оригинал→копия); клон создаётся один раз и
     * кладётся в карту до обхода соседей (защита от циклов).
     *
     * Время O(V+E), память O(V).
     */
    public Node cloneGraph(Node node) {
        if (node == null) return null;
        Map<Node, Node> visited = new HashMap<>();
        return dfs(node, visited);
    }

    private Node dfs(Node node, Map<Node, Node> visited) {
        Node clone = visited.get(node);
        if (clone != null) return clone;
        clone = new Node();
        clone.val = node.val;
        clone.neighbors = new ArrayList<>();
        visited.put(node, clone);
        for (Node nb : node.neighbors) clone.neighbors.add(dfs(nb, visited));
        return clone;
    }
}
