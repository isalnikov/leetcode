/**
 * LeetCode 1359 — Count All Valid Pickup and Delivery Options (Hard).
 * https://leetcode.com/problems/count-all-valid-pickup-and-delivery-options/
 * Accepted (Java). Arbiter: выбран B (local-deepseek) — пришёл первым;
 * примеры 1, 6, 90 + брутфорс перестановками n<=4 (1, 6, 90, 2520), n=500 → 764678010.
 *
 * ЧТО: n заказов (P_i, D_i), P_i раньше D_i; число последовательностей из 2n
 * событий по модулю 1e9+7; n<=500.
 *
 * ПОЧЕМУ: вставка заказа i — выбор 2 позиций из 2i, порядок P→D фиксирован:
 * C(2i,2) = i(2i-1); dp = dp * i * (2i-1) mod. O(n) время, O(1) память.
 *
 * МИНИ-ПРИМЕР: n=1: 1; n=2: 2*3=6; n=3: 6*15=90.
 */
package com.isalnikov.leetcode.deepseek;

public class CountAllValidPickupAndDeliveryOptions {

    /**
     * Мультипликативная формула по числу заказов.
     */
    public int countOrders(int n) {
        final long MOD = 1_000_000_007L;
        long dp = 1L;
        for (int i = 1; i <= n; i++) {
            dp = dp * i % MOD * (2L * i - 1) % MOD;
        }
        return (int) dp;
    }
}
