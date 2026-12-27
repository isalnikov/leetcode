/**
 * LeetCode 1178 — Number of Valid Words for Each Puzzle (Hard).
 * https://leetcode.com/problems/number-of-valid-words-for-each-puzzle/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * пример [1,1,3,2,4,0] + 300 случайных тестов против полного перебора.
 *
 * ЧТО: words[]; puzzles[] (7 различных букв). Word валиден для puzzle, если
 * содержит puzzle[0] и все буквы word есть в puzzle; вернуть счётчики.
 *
 * ПОЧЕМУ: слово → 26-битная маска букв (повторы не важны), частоты в HashMap;
 * слово валидно ⇔ его маска ⊆ маски puzzle и содержит бит первой буквы.
 * Для puzzle перебираем 2^6=64 подмножества остальных 6 букв + первая буква,
 * суммируем freq. O(сумма длин + P*64).
 *
 * МИНИ-ПРИМЕР: "aboveyz" (первая 'a') → только "aaaa"{a} → 1;
 *   "actresz" → "aaaa"{a}, "actt"{a,c,t}, "actor"{a,c,o,r,t}, "access"{a,c,e,s} → 4.
 * Сложность: O(Σ|words| + P*64) время, O(W) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NumberOfValidWordsForEachPuzzle {

    /**
     * Маски слов + перебор 64 подмасок с первой буквой.
     */
    public List<Integer> findNumOfValidWords(String[] words, String[] puzzles) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (String word : words) {
            int mask = 0;
            for (int i = 0; i < word.length(); i++) {
                mask |= 1 << (word.charAt(i) - 'a');
            }
            freq.merge(mask, 1, Integer::sum);
        }

        List<Integer> answer = new ArrayList<>(puzzles.length);
        for (String puzzle : puzzles) {
            int firstBit = 1 << (puzzle.charAt(0) - 'a');
            int puzzleMask = 0;
            for (int i = 0; i < puzzle.length(); i++) {
                puzzleMask |= 1 << (puzzle.charAt(i) - 'a');
            }
            int rest = puzzleMask ^ firstBit;
            int count = 0;
            int sub = rest;
            while (true) {
                count += freq.getOrDefault(sub | firstBit, 0);
                if (sub == 0) {
                    break;
                }
                sub = (sub - 1) & rest;
            }
            answer.add(count);
        }
        return answer;
    }
}
