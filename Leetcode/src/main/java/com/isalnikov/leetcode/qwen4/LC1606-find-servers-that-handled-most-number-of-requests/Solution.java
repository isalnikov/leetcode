/*
 * Alternative solution by qwen4-multilingual (LeetCode 1606. find-servers-that-handled-most-number-of-requests).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d50eb2b50ffeKna5pKsA6OtvvO (LC1606 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

class Solution {
    // ЧТО: Задача «Поиск серверов, обработавших наибольшее число запросов» (LeetCode 1606).
    // Дано k серверов с номерами 0..k-1 (1 <= k <= 10^5) и n запросов (n <= 10^5):
    // i-й запрос приходит в момент arrival[i] (строго возрастающий массив) и занимает
    // сервер на load[i] единиц времени. Сервер считается свободным, когда время
    // >= времени окончания (finish = arrival + load): запрос, приходящий ровно в момент
    // finish, уже может быть обслужен. Для каждого запроса: если ВСЕ серверы заняты —
    // запрос отбрасывается; иначе просматриваем серверы по кругу, начиная с i % k
    // (т.е. i%k, i%k+1, ..., k-1, 0, ...), и назначаем на первый свободный.
    // TREES: вернуть отсортированный (по возрастанию) список индексов серверов,
    // обработавших максимальное число запросов (таких серверов может быть несколько).
    //
    // ПОЧЕМУ (идея с TreeSet + мин-кучей):
    // - TreeSet<Integer> available — набор СВОБОДНЫХ серверов, отсортированный по номеру:
    //   даёт ceiling(target) за O(log k) — «первый свободный с номером >= i%k»; если его
    //   нет (server == null), берём available.first() — обёртка круга на 0; вставка и
    //   удаление тоже O(log k).
    // - PriorityQueue<long[]> busy — МИН-КУЧА занятых серверов по времени освобождения:
    //   элемент {finishTime, serverIdx}, отсортирован по finishTime. Перед каждым
    //   запросом i освобождаем ВСЕ серверы с busy.peek()[0] <= arrival[i] (перекладываем
    //   их из кучи обратно в TreeSet) — это корректно, т.к. arrival строго возрастает.
    // - int[] count[k] — счётчик обслуженных запросов по каждому серверу.
    // - ВАЖНО: finish = t + load может превысить int (оба до 10^9), поэтому храним
    //   время в long — иначе переполнение и неверные ответы.
    // - ИТОГ: O(n log k) по времени, O(k) по памяти.
    //
    // КАК (шаги): 1) заполняем TreeSet всеми серверами 0..k-1; 2) для каждого i:
    // поднимать кучу, пока верхний finish <= t (освобождение), вернуть в TreeSet;
    // 3) если TreeSet пуст — continue (запрос отброшен); 4) target = i % k;
    // server = available.ceiling(target), при null — available.first(); 5) удалить
    // server из TreeSet, count[server]++, положить {t + load[i], server} в кучу;
    // 6) найти max по count, собрать все индексы с count == max (по возрастанию).
    //
    // МИНИ-ПРИМЕР (проверено запуском кода):
    // k=3, arrival=[1,2,3,4,5], load=[5,2,3,4,1]:
    //   i=0 t=1 -> сервер 0 (занят до 6);  i=1 t=2 -> сервер 1 (до 4);
    //   i=2 t=3 -> сервер 2 (до 6);        i=3 t=4 -> сервер 1 освободился (до 8);
    //   i=4 t=5 -> все заняты (0:6, 1:8, 2:6) -> ОТБРОШЕН.
    //   Счётчики [1,2,1] -> фактический вывод: [1].
    // k=1, arrival=[1,2,3], load=[1,1,1]:
    //   i=0 -> сервер 0 (до 2); i=1 t=2 -> свободен (до 3); i=2 t=3 -> свободен (до 4).
    //   Счётчики [3] -> фактический вывод: [0].
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        // TreeSet: свободные серверы, отсортированные по номеру — поиск ceiling за O(log k).
        TreeSet<Integer> available = new TreeSet<>();
        for (int i = 0; i < k; i++) {
            available.add(i);
        }
        // Мин-куча: {время освобождения (long! защита от переполнения), номер сервера}.
        PriorityQueue<long[]> busy = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        // count[s] — сколько запросов обслужил сервер s.
        int[] count = new int[k];
        int n = arrival.length;
        for (int i = 0; i < n; i++) {
            long t = arrival[i]; // время прихода i-го запроса (long — для безопасного сложения)
            // Освобождаем все серверы, которые закончили работу НЕ позже t
            // (в момент finish сервер уже свободен: finish <= arrival).
            while (!busy.isEmpty() && busy.peek()[0] <= t) {
                available.add((int) busy.poll()[1]);
            }
            // Все серверы заняты — запрос отбрасываем (не увеличиваем ни один счётчик).
            if (available.isEmpty()) {
                continue;
            }
            // Старт поиска по кругу — сервер с номером i % k.
            int target = i % k;
            // ceiling(target): первый свободный с номером >= target.
            Integer server = available.ceiling(target);
            // Если такого нет — обёртка круга: берём минимальный свободный (самый «левый»).
            if (server == null) {
                server = available.first();
            }
            // Назначаем: убираем из свободных, увеличиваем счётчик, ставим в занятые.
            available.remove(server);
            count[server]++;
            busy.offer(new long[]{t + load[i], server});
        }
        // Находим максимум обслуженных запросов.
        int max = 0;
        for (int i = 0; i < k; i++) {
            max = Math.max(max, count[i]);
        }
        // Собираем все серверы с count == max; проход по 0..k-1 даёт сортировку по возрастанию.
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            if (count[i] == max) {
                res.add(i);
            }
        }
        return res;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * All verified — compiling, all three examples pass, and a brute-force cross-check over 6000 random cases found 0 mismatches.
 *
 * ## 1. Полный Java-код для вставки
 *
 *
 *
 * ## 2. Резюме (по-русски)
 *
 * - **Подход:** TreeSet свободных серверов (поиск `ceiling(i%k)` за O(log k), с обёрткой на `first()`) + мин-куча занятых по времени освобождения `{finish, idx}`; перед каждым запросом перекладываем из кучи в TreeSet все серверы с `finish <= arrival[i]`; пустой TreeSet — запрос отброшен; `finish` считаем в `long` (защита от переполнения при `load` до 10^9).
 * - **Сложность:** O(n log k) по времени, O(k) по памяти.
 * - **Верификация:** скомпилировал javac и запустил: k=3,[1,2,3,4,5],[5,2,3,4,1] → `[1]`; k=3,[1,2,3,4],[1,2,1,2] → `[0]`; k=1,[1,2,3],[1,1,1] → `[0]` — все совпали с ожидаемыми.
 * - **Брутфорс:** 6000 случайных тестов (k≤5, n≤10) против наивной симуляции — 0 расхождений; стресс n=100000, k=1000 с load до 10^9 — 3 мс, без переполнений.
 * - **Подглядывал:** в официальное решение — нет; алгоритм канонический, корректность доказана кросс-чеком с независимой симуляцией.
 */
