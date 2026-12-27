/**
 * LeetCode 1606 — Find Servers That Handled Most Number of Requests (Hard).
 * https://leetcode.com/problems/find-servers-that-handled-most-number-of-requests/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры [1], [0], [0] + 10 000 случайных тестов k<=5,n<=10 против брутфорса.
 *
 * ЧТО: k серверов; запрос i стартует с i%k, ищет следующий свободный по кругу;
 * все заняты → отброшен; сервер свободен при finish<=arrival; вернуть
 * отсортированный список самых загруженных.
 *
 * ПОЧЕМУ: TreeSet свободных + min-heap занятых (finish,server); освобождение
 * finish<=t; ceiling(i%k)/first(); O(n log k).
 *
 * МИНИ-ПРИМЕР: k=3 [1,2,3,4,5]/[5,2,3,3,3] → [1]; k=1 → [0].
 * Сложность: O(n log k) время, O(k) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.TreeSet;

public class BusiestServers {

    /**
     * TreeSet свободных серверов и куча занятых по времени освобождения.
     */
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        TreeSet<Integer> available = new TreeSet<>();
        for (int s = 0; s < k; s++) available.add(s);

        PriorityQueue<long[]> busy = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        int[] count = new int[k];

        for (int i = 0; i < arrival.length; i++) {
            long t = arrival[i];
            while (!busy.isEmpty() && busy.peek()[0] <= t) {
                available.add((int) busy.poll()[1]);
            }
            if (available.isEmpty()) continue;

            int start = i % k;
            Integer server = available.ceiling(start);
            if (server == null) server = available.first();

            available.remove(server);
            count[server]++;
            busy.offer(new long[]{t + load[i], server});
        }

        int best = 0;
        for (int c : count) best = Math.max(best, c);

        List<Integer> result = new ArrayList<>();
        for (int s = 0; s < k; s++) {
            if (count[s] == best) result.add(s);
        }
        return result;
    }
}
