/*
 * Alternative solution by qwen4-multilingual (LeetCode 341. flatten-nested-list-iterator).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56e5b1baffee9V8h7Hm4mQKoA (LC341 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/*
 * LeetCode 341 — Flatten Nested List Iterator (Medium)
 *
 * Задача: вложенный список NestedInteger (число ИЛИ вложенный список).
 * Нужен итератор, который «разворачивает» структуру в последовательность
 * чисел в порядке обхода в глубину (pre-order) и выдаёт их по одному.
 * hasNext() — амортизированно O(1) и НЕ потребляет элемент;
 * next() — возвращает следующее число.
 *
 * Идея (стек, обход в глубину):
 *   - В конструкторе кладём все элементы входного списка в стек
 *     в ОБРАТНОМ порядке, чтобы первый элемент лежал на вершине.
 *   - hasNext(): пока вершина стека — не число, извлекаем её и
 *     кладём её детей обратно в стек в ОБРАТНОМ порядке (иначе нарушится
 *     порядок pre-order). Так «раскрываем» вложенность лениво.
 *   - hasNext() проверяет только вершину — ничего не потребляет.
 *
 * Сложность: каждый элемент пушется и всплывёт из стека ровно один раз,
 * значит амортизированно O(1) на next()/hasNext(); память O(G+D),
 * где G — число чисел, D — максимальная глубина вложенности.
 */
public class NestedIterator implements Iterator<Integer> {

    // Стек «отложенных» элементов: сверху — тот, который следующим станет числом
    private final Deque<NestedInteger> stack = new ArrayDeque<>();

    public NestedIterator(List<NestedInteger> nestedList) {
        // Кладем в обратном порядке, чтобы первый элемент был на вершине стека
        for (int i = nestedList.size() - 1; i >= 0; i--) {
            stack.push(nestedList.get(i));
        }
    }

    @Override
    public Integer next() {
        // hasNext() гарантированно вызывается до next() (требование итератора),
        // поэтому после него на вершине стека точно лежит число
        return stack.pop().getInteger();
    }

    @Override
    public boolean hasNext() {
        // Лениво «раскрываем» списки: пока вершина — не число,
        // извлекаем её и пушим её детей в обратном порядке (сохраняем pre-order)
        while (!stack.isEmpty() && !stack.peek().isInteger()) {
            NestedInteger top = stack.pop();
            List<NestedInteger> children = top.getList();
            for (int i = children.size() - 1; i >= 0; i--) {
                stack.push(children.get(i));
            }
        }
        // Проверяем вершину, ничего не извлекая — hasNext не потребляет
        return !stack.isEmpty() && stack.peek().isInteger();
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Подход: классический итеративный DFS через `Deque`-стек; в конструкторе элементы пушатся в обратном порядке, при «раскрытии» списка его дети пушатся в обратном порядке — это сохраняет pre-order.
 * - `hasNext()` лениво вскрывает вложенность, но никогда не извлекает само число — не потребляет; `next()` просто снимает вершину.
 * - Сложность: амортизированно O(1) на операцию, O(1) память на hasNext (без счётчика-«смайла»), по памяти O(G+D).
 * - Técnica известная (канонический stack-based flatten, «lazier» вариант Леониды); не подглядывал — стандартное решение.
 */
