/**
 * LeetCode 843 — Guess the Word (Hard, interactive).
 * https://leetcode.com/problems/guess-the-word/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * пример и стресс-тесты с локальным FakeMaster: максимум 10 ходов.
 *
 * ЧТО: интерактивная задача; 6-буквенные слова, одно — secret.
 * Master.guess(word) возвращает число совпавших позиций (0..6); угадать
 * secret не более чем за 10 вызовов.
 *
 * ПОЧЕМУ: после ответа m остаются только слова с ровно m совпадениями с
 * pivot (secret гарантированно среди них). Pivot выбираем минимаксом —
 * минимизируем максимальный размер корзины по числу совпадений 0..6.
 *
 * МИНИ-ПРИМЕР: pivot "acckzz", secret "abcczz" → 4 совпадения; фильтр
 *   ["acckzz","ccbazz","eiowzz","abcczz"] (совпадения 6,3,2,4) оставляет
 *   только "abcczz" → второй guess → 6 → победа за 2 хода.
 * Сложность: O(10 * n^2 * 6) = O(n^2), память O(n); n <= 100.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GuessTheWord {

    /**
     * Интерфейс Master (в судье LeetCode предоставляется платформой).
     */
    public interface Master {
        int guess(String word);
    }

    /**
     * Минимаксный выбор pivot + фильтрация кандидатов.
     */
    public void findSecretWord(String[] words, Master master) {
        List<String> candidates = new ArrayList<>(Arrays.asList(words));

        for (int attempt = 0; attempt < 10 && !candidates.isEmpty(); attempt++) {
            String pivot = choosePivot(candidates);
            int matches = master.guess(pivot);
            if (matches == 6) {
                return;
            }

            List<String> next = new ArrayList<>();
            for (String word : candidates) {
                if (countMatches(word, pivot) == matches) {
                    next.add(word);
                }
            }
            candidates = next;
        }
    }

    private String choosePivot(List<String> candidates) {
        String best = candidates.get(0);
        int bestWorst = Integer.MAX_VALUE;

        for (String pivot : candidates) {
            int[] buckets = new int[7];
            for (String word : candidates) {
                buckets[countMatches(word, pivot)]++;
            }

            int worst = 0;
            for (int size : buckets) {
                worst = Math.max(worst, size);
            }

            if (worst < bestWorst) {
                bestWorst = worst;
                best = pivot;
                if (bestWorst <= 1) {
                    break;
                }
            }
        }
        return best;
    }

    private int countMatches(String a, String b) {
        int matches = 0;
        for (int i = 0; i < 6; i++) {
            if (a.charAt(i) == b.charAt(i)) {
                matches++;
            }
        }
        return matches;
    }
}
