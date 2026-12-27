/**
 * LeetCode 284 — Peeking Iterator (Medium, design).
 * https://leetcode.com/problems/peeking-iterator/
 * Accepted (Java). Выбрано арбитром GhostLine (оба кандидата корректны).
 * На LeetCode Iterator объявлен шаблоном; здесь — standalone с импортом.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Iterator;

public class PeekingIterator implements Iterator<Integer> {

    private Iterator<Integer> it;
    private Integer cached;      // буфер следующего элемента
    private boolean hasCached;   // есть ли валидный элемент в буфере

    /**
     * Задача: итератор с peek() (посмотреть следующий, не сдвигаясь).
     *
     * Инсайт (буфер): конструктор читает первый элемент; next() отдаёт буфер и
     * подтягивает следующий; hasNext() = буфер валиден.
     *
     * Все операции O(1), память O(1).
     */
    public PeekingIterator(Iterator<Integer> iterator) {
        this.it = iterator;
        if (it.hasNext()) { cached = it.next(); hasCached = true; }
    }

    public Integer peek() { return cached; }

    @Override
    public Integer next() {
        Integer ret = cached;
        if (it.hasNext()) { cached = it.next(); hasCached = true; }
        else { cached = null; hasCached = false; }
        return ret;
    }

    @Override
    public boolean hasNext() { return hasCached; }
}
