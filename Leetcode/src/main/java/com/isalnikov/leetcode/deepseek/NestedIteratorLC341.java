/**
 * LeetCode 341 — Flatten Nested List Iterator (Medium, интерактивная).
 * https://leetcode.com/problems/flatten-nested-list-iterator/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 *
 * Standalone-копия для репозитория: локальный NestedInteger-стаб,
 * так как на LeetCode интерфейс предоставляется платформой.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

public class NestedIteratorLC341 {

    /** Локальный стаб интерфейса NestedInteger (на LC предоставляется платформой). */
    public interface NestedInteger {
        boolean isInteger();
        Integer getInteger();
        List<NestedInteger> getList();
    }

    /**
     * Задача: итератор по «развёрнутому» вложенному списку (pre-order).
     *
     * Инсайт: стек; в конструкторе и при раскрытии списка дети кладутся
     * в ОБРАТНОМ порядке → pre-order сохраняется; hasNext() не потребляет.
     *
     * amortized O(1) на операцию, память O(G+D).
     */
    public static class NestedIterator implements Iterator<Integer> {
        private final Deque<NestedInteger> stack;

        public NestedIterator(List<NestedInteger> nestedList) {
            stack = new ArrayDeque<>();
            for (int i = nestedList.size() - 1; i >= 0; i--) {
                stack.push(nestedList.get(i));
            }
        }

        @Override
        public Integer next() {
            return stack.pop().getInteger();
        }

        @Override
        public boolean hasNext() {
            while (!stack.isEmpty() && !stack.peek().isInteger()) {
                NestedInteger top = stack.pop();
                List<NestedInteger> list = top.getList();
                for (int i = list.size() - 1; i >= 0; i--) {
                    stack.push(list.get(i));
                }
            }
            return !stack.isEmpty() && stack.peek().isInteger();
        }
    }

    // --- Вспомогательные классы для сборки входных данных ---

    static class IntNI implements NestedInteger {
        private final int v;
        IntNI(int v) { this.v = v; }
        @Override public boolean isInteger() { return true; }
        @Override public Integer getInteger() { return v; }
        @Override public List<NestedInteger> getList() { return null; }
    }

    static class ListNI implements NestedInteger {
        private final List<NestedInteger> l;
        ListNI(List<NestedInteger> l) { this.l = l; }
        @Override public boolean isInteger() { return false; }
        @Override public Integer getInteger() { return null; }
        @Override public List<NestedInteger> getList() { return l; }
    }

    public static void main(String[] args) {
        List<NestedInteger> in = new ArrayList<>();
        in.add(new IntNI(1));
        List<NestedInteger> inner = new ArrayList<>();
        inner.add(new IntNI(4));
        inner.add(new ListNI(new ArrayList<>(List.of(new IntNI(6)))));
        in.add(new ListNI(inner));
        in.add(new IntNI(13));
        NestedIterator it = new NestedIterator(in);
        List<Integer> out = new ArrayList<>();
        while (it.hasNext()) out.add(it.next());
        System.out.println(out); // [1, 4, 6, 13]
    }
}
