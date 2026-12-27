/*
 * Alternative solution by qwen4-multilingual (LeetCode 382. linked-list-random-node).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56b5cfb0ffeCGcE4z7Ob60U8Q (LC382 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

/**
 * Задача 382: случайный узел односвязного списка, все узлы равновероятны.
 *
 * Идея — резервуарная выборка (Algorithm R, резервуар размера 1):
 * идём по списку и считаем i (1-based). Для каждого i-го элемента
 * с вероятностью 1/i (это ровно rnd.nextInt(i) == 0) заменяем кандидата.
 * Матиндом (индукцией) доказывается, что после прохода каждый из n
 * элементов остаётся кандидатом с вероятностью 1/n — равномерность.
 *
 * Сложность: конструктор — O(1) (только сохраняем head);
 * getRandom() — O(n) время, O(1) дополнительная память (список не копируем).
 */
class Solution {
    private ListNode head;
    private Random rnd;

    public Solution(ListNode head) {
        this.head = head;
        this.rnd = new Random();
    }

    public int getRandom() {
        int result = 0;
        int i = 1; // индекс текущего узла, 1-based
        for (ListNode node = head; node != null; node = node.next) {
            // с вероятностью 1/i заменяем текущего кандидата:
            if (rnd.nextInt(i) == 0) {
                result = node.val;
            }
            i++;
        }
        return result;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме (RU):**
 * - Метод: резервуарная выборка (Algorithm R) размера 1 — один проход по списку, кандидат заменяется с вероятностью 1/i на i-м шаге.
 * - garantiza равномерность: каждый узел в итоге выбран с вероятностью 1/n (классический результат индукции для R).
 * - Сложность: getRandom — O(n) время, O(1) память; конструктор — O(1).
 * - Использована известная техника (резервуарная выборка из статистики), без подглядывания; реализация ровно по шаблону из условия.
 */
