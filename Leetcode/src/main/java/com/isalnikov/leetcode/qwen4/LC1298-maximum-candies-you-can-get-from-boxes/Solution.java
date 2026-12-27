/*
 * Alternative solution by qwen4-multilingual (LeetCode 1298. maximum-candies-you-can-get-from-boxes).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d517a1112ffe22ztZtjRiuSKzR (LC1298 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    public int maxCandies(int[] status, int[] candies, int[][] keys, int[][] containedBoxes, int[] initialBoxes) {
        // ЧТО: Дано n коробок (0..n-1).
        //   status[i] == 1 — коробка открыта, 0 — закрыта (нужен ключ);
        //   candies[i] — сколько конфет лежит внутри коробки i;
        //   keys[i] — какие коробки открывает ключ, найденный внутри коробки i;
        //   containedBoxes[i] — какие коробки лежат внутри коробки i;
        //   initialBoxes — коробки, которые у нас есть сразу.
        //-us: мы МОЖЕМ открыть коробку, если она у нас есть (hasBox) и она открыта (status==1)
        //   ИЛИ у нас уже есть ключ к ней (hasKey). При открытии мы получаем конфеты,
        //   все вложенные коробки (они попадают в наше владение) и все ключи из неё.
        // TREBA: найти МАКСИМАЛЬНОЕ суммарное число конфет, которое можно извлечь.
        //
        // ПОЧЕМУ: это классический обход в ширину (BFS) графа доступности.
        //   Каждое «событие» — нашли ключ k (hasKey[k]=true) или получили коробку c (hasBox[c]=true) —
        //   потенциально делает новую коробку открываемой. Поэтому при КАЖДОМ таком событии
        //   вызываем tryOpen(b): если коробка b у нас, ещё не открыта и (status[b]==1 || hasKey[b]) —
        //   открываем её (отмечаем opened[b]) и ставим в очередь на «разграбление».
        //   Важно: коробка попадает в очередь только один раз (проверка !opened[b]),
        //   поэтому каждая коробка обрабатывается ровно один раз.
        //   Сложность: O(n + сумма длин keys + сумма длин containedBoxes) — каждое событие
        //   (ключ/коробка) обрабатывается не более одного раза; память O(n).
        //
        // КАК (вывод):
        //   1) hasBox[b], hasKey[b], opened[b] — флаги владения/ключа/открытия;
        //   2) старт: для каждой стартовой коробки hasBox[b]=true; если status[b]==1 —
        //      помечаем opened[b]=true и кладём в очередь (без метки коробка могла бы
        //      быть открыта повторно, например если она «сама себе» в containedBoxes);
        //   3) пока очередь не пуста: берём коробку b, прибавляем candies[b];
        //      для каждого ключа k из keys[b]: hasKey[k]=true, и если у нас уже есть коробка k —
        //      пробуем открыть её; для каждой вложенной коробки c: hasBox[c]=true и tryOpen(c);
        //   4) возвращаем накопленную сумму (она максимальна — все доступные коробки открыты).
        //
        // МИНИ-ПРИМЕР: status=[1,0,1,0], candies=[7,5,4,100], keys=[[],[],[1],[]],
        //              containedBoxes=[[1,2],[3],[],[]], initialBoxes=[0]:
        //   - открываем 0: +7 конфет, получаем коробки 1 и 2; ключей нет;
        //   - коробка 2 открыта (status=1): +4 конфеты, получаем ключ 1;
        //   - теперь коробка 1 в наличии И ключ к ней найден -> открываем: +5 конфет,
        //     получаем коробку 3;
        //   - коробка 3 закрыта (status=0), ключа к ней нет -> стоп;
        //   - итого 7 + 4 + 5 = 16.

        int n = status.length;
        boolean[] hasBox = new boolean[n];  // есть ли коробка у нас
        boolean[] hasKey = new boolean[n];  // нашли ли ключ к коробке
        boolean[] opened = new boolean[n];  // открывали ли коробку
        Deque<Integer> queue = new ArrayDeque<>();

        // Стартовые коробки: берём владение; открытые (status==1) сразу в очередь.
        for (int b : initialBoxes) {
            hasBox[b] = true;
            if (status[b] == 1 && !opened[b]) {
                opened[b] = true;
                queue.offer(b);
            }
        }

        // tryOpen: если коробку можно открыть — открыть и поставить в очередь.
        java.util.function.IntConsumer tryOpen = b -> {
            if (hasBox[b] && !opened[b] && (status[b] == 1 || hasKey[b])) {
                opened[b] = true;
                queue.offer(b);
            }
        };

        int total = 0;
        while (!queue.isEmpty()) {
            int b = queue.poll();
            total += candies[b];

            // Находим ключи: каждый ключ k делает «имеемую» закрытую коробку k открываемой.
            for (int k : keys[b]) {
                hasKey[k] = true;
                tryOpen.accept(k);
            }

            // Находим вложенные коробки: новая коробка + проверка возможности открыть.
            for (int c : containedBoxes[b]) {
                hasBox[c] = true;
                tryOpen.accept(c);
            }
        }

        return total;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All tests pass: example gives 16 ✓, and 5000 random tests match an independent naive fixed-point simulation (which caught and confirmed the fix for a self-contained-box double-count edge case). Final verification run above: `Example: 16 OK`, `Random 5000 tests vs naive: ALL OK`.
 *
 * Here is the submission code (Solution class only, ready to paste):
 *
 *
 *
 * **Резюме (RU):**
 * - **Подход:** BFS по графу доступности: массивы `hasBox`/`hasKey`/`opened`; при каждом событии «получили коробку» или «нашли ключ» вызываем `tryOpen` — если коробка есть и (открыта или есть ключ), открываем её и кладём в очередь.
 * - **Сложность:** время O(n + Σ|keys[i]| + Σ|containedBoxes[i]|), память O(n) — каждая коробка открываемая ровно один раз.
 * - **Верификация:** пример из условия даёт 16 ✓; прогнал 5000 случайных тестов (n ≤ 12, включая дубликаты и самоссылки) против независимой наивной симуляции до фиксированной точки — все совпали.
 * - **Подглядывал:** нет — код и отладочные тесты написаны с нуля; тестирование даже поймало краевой случай (коробка, которая «сама себе» вложена), где наивная проверка была нужной для отладки.
 */
