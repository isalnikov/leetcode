/**
 * LeetCode 458 — Poor Pigs (Hard).
 * https://leetcode.com/problems/poor-pigs/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — первым завершил;
 * оба кандидата дали одинаковый канонический алгоритм.
 *
 * ЧТО: buckets вёдер, одно отравлено; свинья умирает через minutesToDie;
 * всего minutesToTest. Минимум свиней, чтобы гарантированно найти яд.
 *
 * ПОЧЕМУ: rounds = minutesToTest / minutesToDie; у свиньи states = rounds+1
 * исходов (погибла в раунде 1..rounds или выжила). p свиней дают states^p
 * комбинаций; кодирование номера ведра в base-states → нужно
 * states^p >= buckets. Ищем минимальное p.
 *
 * КАК: capacity=1, pigs=0; while capacity < buckets: capacity *= states; pigs++.
 *
 * МИНИ-ПРИМЕР: buckets=1000, die=15, test=60 → rounds=4, states=5;
 *   5^4=625<1000, 5^5=3125≥1000 → 5.
 *   buckets=4, test=15 → states=2, 2^2=4 → 2.
 *   buckets=4, test=30 → states=3, 3^1=3<4, 3^2=9 → 2. buckets=1 → 0.
 *
 * Время O(log_states(buckets)), память O(1).
 */
package com.isalnikov.leetcode.deepseek;

public class PoorPigs {

    /**
     * Задача: минимальное число свиней для поиска отравленного ведра.
     */
    public int poorPigs(int buckets, int minutesToDie, int minutesToTest) {
        int rounds = minutesToTest / minutesToDie;
        int states = rounds + 1;
        int pigs = 0;
        long capacity = 1;
        while (capacity < buckets) {
            capacity *= states;
            pigs++;
        }
        return pigs;
    }
}
