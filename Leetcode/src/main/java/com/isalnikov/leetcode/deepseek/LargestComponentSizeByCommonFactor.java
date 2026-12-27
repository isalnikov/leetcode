/**
 * LeetCode 952 — Largest Component Size by Common Factor (Hard).
 * https://leetcode.com/problems/largest-component-size-by-common-factor/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 4 и 2 + 700 случайных тестов против O(n^2) gcd+BFS.
 *
 * ЧТО: nums n<=2e4, nums[i]<=1e5; граф на индексах: ребро при gcd>1; вернуть
 * размер максимальной компоненты связности.
 *
 * ПОЧЕМУ: gcd>1 ⇔ общий простой делитель. Факторизуем каждое число на
 * различные простые p; firstIndex[p] — первый индекс с делителем p; DSU
 * объединяет i с firstIndex[p]. Число 1 изолировано (размер 1).
 * Ответ — максимальный size корня.
 *
 * МИНИ-ПРИМЕР: [4,6,15,35]: 4→{2}; 6→{2,3} union(1,0); 15→{3,5} union(2,1);
 *   35→{5,7} union(3,2) → 4. [20,50,9,63]: {0,1} и {2,3} → 2.
 * Сложность: O(n sqrt(maxA) + n α(n)) время, O(n + maxA) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.Arrays;

public class LargestComponentSizeByCommonFactor {

    /**
     * DSU + разложение на простые делители.
     */
    public int largestComponentSize(int[] nums) {
        int n = nums.length;
        int maxA = 0;
        for (int x : nums) {
            maxA = Math.max(maxA, x);
        }

        int[] parent = new int[n];
        int[] size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int[] firstIndex = new int[maxA + 1];
        Arrays.fill(firstIndex, -1);

        for (int i = 0; i < n; i++) {
            int x = nums[i];
            for (int p = 2; (long) p * p <= x; p++) {
                if (x % p == 0) {
                    if (firstIndex[p] == -1) {
                        firstIndex[p] = i;
                    } else {
                        union(parent, size, i, firstIndex[p]);
                    }
                    while (x % p == 0) {
                        x /= p;
                    }
                }
            }
            if (x > 1) {
                if (firstIndex[x] == -1) {
                    firstIndex[x] = i;
                } else {
                    union(parent, size, i, firstIndex[x]);
                }
            }
        }

        int answer = 0;
        for (int i = 0; i < n; i++) {
            answer = Math.max(answer, size[find(parent, i)]);
        }
        return answer;
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int[] parent, int[] size, int a, int b) {
        int ra = find(parent, a);
        int rb = find(parent, b);
        if (ra == rb) {
            return;
        }
        if (size[ra] < size[rb]) {
            int tmp = ra;
            ra = rb;
            rb = tmp;
        }
        parent[rb] = ra;
        size[ra] += size[rb];
    }
}
