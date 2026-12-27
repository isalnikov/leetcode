/**
 * LeetCode 1157 — Online Majority Element In Subarray (Hard, design).
 * https://leetcode.com/problems/online-majority-element-in-subarray/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * пример (1, -1, 2) + 400 случайных массивов / 31 599 запросов против брутфорса;
 * стресс n=20000, Q=10000 (~16 мс).
 *
 * ЧТО: MajorityChecker(arr); query(left,right,threshold) → элемент, встречающийся
 * >= threshold раз (2*threshold > len гарантировано), или -1.
 *
 * ПОЧЕМУ: для строгого большинства работает Бойер-Мур; дерево отрезков хранит
 * свёртку (кандидат, баланс) → кандидат за O(log n); кандидат проверяем по
 * списку позиций (lower/upper bound). Merge: равные кандидаты → сумма балансов,
 * иначе разность. Детерминированно, O(n + Q log n).
 *
 * МИНИ-ПРИМЕР: [1,1,2,2,1,1]: (0,5,4) → 1; (0,3,3) → -1; (2,3,2) → 2.
 * Сложность: O(n) построение, O(log n) запрос, O(n) память.
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MajorityCheckerLC1157 {

    private final int[] arr;
    private final Map<Integer, List<Integer>> positions = new HashMap<>();
    private final int[] cand;
    private final int[] bal;
    private final int n;

    public MajorityCheckerLC1157(int[] arr) {
        this.arr = arr;
        this.n = arr.length;
        for (int i = 0; i < n; i++) {
            positions.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }
        cand = new int[4 * n + 4];
        bal = new int[4 * n + 4];
        build(1, 0, n - 1);
    }

    private void build(int node, int l, int r) {
        if (l == r) {
            cand[node] = arr[l];
            bal[node] = 1;
            return;
        }
        int mid = (l + r) >>> 1;
        build(node << 1, l, mid);
        build(node << 1 | 1, mid + 1, r);
        pull(node);
    }

    private void pull(int node) {
        int left = node << 1;
        int right = left | 1;
        int lc = cand[left], lb = bal[left];
        int rc = cand[right], rb = bal[right];

        if (lb == 0) {
            cand[node] = rc;
            bal[node] = rb;
        } else if (rb == 0) {
            cand[node] = lc;
            bal[node] = lb;
        } else if (lc == rc) {
            cand[node] = lc;
            bal[node] = lb + rb;
        } else if (lb > rb) {
            cand[node] = lc;
            bal[node] = lb - rb;
        } else {
            cand[node] = rc;
            bal[node] = rb - lb;
        }
    }

    public int query(int left, int right, int threshold) {
        long vote = queryTree(1, 0, n - 1, left, right);
        int candidate = (int) (vote >> 32);
        int balance = (int) vote;
        if (balance == 0) return -1;

        List<Integer> pos = positions.get(candidate);
        int count = upperBound(pos, right) - lowerBound(pos, left);
        return count >= threshold ? candidate : -1;
    }

    private long queryTree(int node, int l, int r, int ql, int qr) {
        if (qr < l || r < ql) return 0L;
        if (ql <= l && r <= qr) return pack(cand[node], bal[node]);
        int mid = (l + r) >>> 1;
        long leftVote = queryTree(node << 1, l, mid, ql, qr);
        long rightVote = queryTree(node << 1 | 1, mid + 1, r, ql, qr);
        return merge(leftVote, rightVote);
    }

    private static long pack(int candidate, int balance) {
        return ((long) candidate << 32) | (balance & 0xffffffffL);
    }

    private static long merge(long a, long b) {
        int ca = (int) (a >> 32), ba = (int) a;
        int cb = (int) (b >> 32), bb = (int) b;
        if (ba == 0) return b;
        if (bb == 0) return a;
        if (ca == cb) return pack(ca, ba + bb);
        if (ba > bb) return pack(ca, ba - bb);
        return pack(cb, bb - ba);
    }

    private static int lowerBound(List<Integer> list, int target) {
        int lo = 0, hi = list.size();
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (list.get(mid) < target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    private static int upperBound(List<Integer> list, int target) {
        int lo = 0, hi = list.size();
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (list.get(mid) <= target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }
}
