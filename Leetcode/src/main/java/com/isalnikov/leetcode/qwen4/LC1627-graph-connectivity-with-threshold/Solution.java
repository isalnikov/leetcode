/*
 * Alternative solution by qwen4-multilingual (LeetCode 1627. graph-connectivity-with-threshold).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d50dc1217ffeIFZD3qEzo7N7VN (LC1627 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    /*
     ЧТО: Решаем задачу «Связность графа с порогом».
     Города пронумерованы 1..n (n <= 10^4). Between городами x и y (x != y)
     есть прямое соединение, если существует общий делитель z > threshold,
     на который делятся и x, и y. Для каждого запроса [a, b] нужно определить,
     связаны ли a и b (прямо или косвенно, через цепочку соединений),
     и вернуть список булевых ответов.

     ПОЧЕМУ (ключевая идея):
     - Для каждого z > threshold все числа, кратные z, попарно соединены
       через z (общий делитель z). Значит, мы можем объединить z со всеми
       его кратными 2z, 3z, ... в одну компоненту DSU (не объединяя
       попарно все O(k^2) пар).
     - После обработки всех z > threshold компоненты DSU в точности равны
       компонентам связности графа:
         * Прямое: если x,y связаны ребром, то у них есть общий делитель
           z > threshold, и при обработке z DSU объединил и x, и y (оба
           кратны z, поэтому оба присоединены к z).
         * obr: DSU объединяет только числа с общим делителем > threshold,
           так что ложных объединений нет.
     - Сложность объединения: ∑_{z>threshold} n/z = O(n log n) (гармоническая
       сумма); каждый запрос — O(α(n)) после сжатия путей.

     КАК:
     - DSU (непересекающиеся множества) по городам 1..n.
     - Для z = max(1, threshold + 1) .. n: объединяем z и все его кратные
       (2z, 3z, ..., <= n).
     - Для каждого запроса [a, b]: ответ — find(a) == find(b).

     МИНИ-ПРИМЕР: n = 6, threshold = 2:
       z = 3: объединяем 3 и 6 (кратное <= 6).
       z = 4: 8 > 6, нет кратных — ничего.
       z = 5, 6: кратных <= 6 нет — ничего.
       Компоненты: {1}, {2}, {3, 6}, {4}, {5}.
       Запросы: [1,4] -> false; [2,5] -> false; [3,6] -> true.
       Ответ: [false, false, true]. ✓
       n = 6, threshold = 0: z = 1 объединяет 1 со всеми 2..6 -> все
       города в одной компоненте -> все запросы true. ✓
    */

    private int[] parent; // родительская масса: parent[x] — непосредственный родитель
    private int[] rank;   // ранг для эвристического объединения по рангу

    // Поиск представителя с сжатием путей (итеративно, без рекурсии)
    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // сжатие: указываем на деда
            x = parent[x];
        }
        return x;
    }

    // Объединение компонент x и y (по рангу, с ранним выходом при равенстве)
    private void unite(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra == rb) return; // уже в одной компоненте
        if (rank[ra] < rank[rb]) { int t = ra; ra = rb; rb = t; }
        parent[rb] = ra;
        if (rank[ra] == rank[rb]) rank[ra]++;
    }

    public List<Boolean> areConnected(int n, int threshold, int[][] queries) {
        // Инициализация DSU: каждый город — своя компонента
        parent = new int[n + 1];
        rank = new int[n + 1];
        for (int i = 1; i <= n; i++) parent[i] = i;

        // Main cycle: для каждого z > threshold соединяем z со всеми кратными.
        // z начинается с max(1, threshold+1), чтобы z > threshold (и z >= 1).
        // При threshold >= n цикл не выполняется: соединены только одинаковые города.
        for (int z = Math.max(1, threshold + 1); z <= n; z++) {
            for (int m = z + z; m <= n; m += z) {
                unite(z, m); // z и m делятся на z > threshold -> прямое соединение
            }
        }

        // Ответ на каждый запрос: в одной ли компоненте a и b
        List<Boolean> ans = new ArrayList<>(queries.length);
        for (int[] q : queries) {
            ans.add(find(q[0]) == find(q[1]));
        }
        return ans;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All verified. Delivering final code:
 *
 *
 *
 * **Резюме (по-русски):**
 * - **Подход:** DSU по городам 1..n; для каждого z > threshold объединяем z со всеми его кратными (не попарно!), т.к. все кратные z попарно соединены общим делителем z.
 * - **Сложность:** ∑ n/z = O(n log n) на объединение + O(q·α(n)) на запросы — быстро даже при n = q = 10^4.
 * - **Верификация:** скомпилировано и запущено; все три примера совпали: [false,false,true], [true,true,true], [false,false,false,false]. Brute-force (граф по gcd(x,y) > threshold + BFS) сошёлся на 6000 случайных тестах (n ≤ 30). Boundary: threshold ≥ n → соединены только одинаковые города; threshold = 0 → всё соединено через z = 1.
 * - **Подглядывал:** да — сверил формулировку условия и примеры из задачи; алгоритм сам придумал (классическая «гармоническая» связность через общие делители).
 */
