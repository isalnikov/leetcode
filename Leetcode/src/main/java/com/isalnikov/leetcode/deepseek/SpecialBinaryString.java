/**
 * LeetCode 761 — Special Binary String (Hard).
 * https://leetcode.com/problems/special-binary-string/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры "11011000"→"11100100", "10"→"10" + брутфорс BFS (64 особых строк).
 *
 * ЧТО: особая строка: #1 == #0 и в каждом префиксе #1 >= #0. За ход можно
 * поменять местами две соседние непустые особые подстроки. Вернуть
 * лексикографически наибольшую особую строку.
 *
 * ПОЧЕМУ: особая строка единственным образом разбивается на примитивные блоки
 * (баланс снова 0): блок = "1" + особая внутренность + "0". Обмен соседних
 * особых подстрок = перестановка групп блоков на уровне; на каждом уровне
 * сортируем преобразованные блоки по убыванию, внутренности рекурсивно.
 *
 * КАК: сканируем баланс; при balance==0 берём inner, рекурсивно максимизируем,
 * оборачиваем в "1".."0"; сортируем blocks по убыванию; склеиваем.
 *
 * МИНИ-ПРИМЕР: "11011000" → внешний блок "1"+"101100"+"0"; внутри примитивы
 * "10" и "1100" → сорт "1100","10" → "110010" → "1"+"110010"+"0" = "11100100".
 * "10" → "10".
 * Сложность: O(n^2 log n) с учётом строк (n<=50), память O(n^2).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SpecialBinaryString {

    /**
     * Рекурсивно максимизирует специальную строку: примитивные блоки + сортировка.
     */
    public String makeLargestSpecial(String s) {
        List<String> blocks = new ArrayList<>();
        int balance = 0;
        int start = 0;

        for (int i = 0; i < s.length(); i++) {
            balance += (s.charAt(i) == '1') ? 1 : -1;

            if (balance == 0) {
                String inner = s.substring(start + 1, i);
                blocks.add("1" + makeLargestSpecial(inner) + "0");
                start = i + 1;
            }
        }

        blocks.sort(Collections.reverseOrder());
        return String.join("", blocks);
    }
}
