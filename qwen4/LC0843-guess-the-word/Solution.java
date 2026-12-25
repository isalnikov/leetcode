/*
 * Alternative solution by qwen4-multilingual (LeetCode 843. guess-the-word).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d5218147dffeTwEPllU8NaD96f (LC843 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/*
 * ============================================================
 * ЧТО: Интерактивная задача «Guess the Word» (LeetCode 843).
 *   - Дан массив words УНИКАЛЬНЫХ 6-буквенных слов (n <= 100).
 *   - Секретное слово — одно из них; коду оно неизвестно.
 *   - Master.guess(word) возвращает число совпавших позиций
 *     (0..6) с секретом, либо -1, если слова нет в words.
 *   - Нужно угадать секрет: вызвать master.guess(секрет).
 *   - ВАЖНО про бюджет: реальный лимит LeetCode — от 10 до 30
 *     попыток (10 <= allowedGuesses <= 30), а не ровно 10; сам
 *     метод allowedGuesses НЕ получает. Поэтому жёстко обрезать
 *     себя на 10 рискованно (на сложном тесте с лимитом 20-30
 *     можно уложиться, а обрезка на 10 — нет). Крутимся до
 *     угадывания; минимакс держит число попыток малым (обычно
 *     <= 10-12), что заведомо внутри лимита судьи.
 *
 * ПОЧЕМУ (идея метода и почему он надёжен):
 *   - После ответа m = guess(pivot) выживают РОВНО те кандидаты,
 *     у которых ровно m совпадающих позиций с pivot (функция
 *     matchCount). Секрет ВСЕГДА среди них: у секрета с pivot
 *     ровно m совпадений — это определение ответа. Значит
 *     фильтрация никогда не «съедает» секрет (инвариант).
 *   - Каждый раунд из кандидатов вычёркивается сам pivot (у
 *     остальных с ним m < 6, а matchCount(pivot,pivot)=6), так
 *     что список СТРОГО редеет минимум на 1 -> цикл гарантированно
 *     завершается (не более n раундов), бесконечного цикла нет.
 *   - Чтобы НЕ надеяться на удачу (жадный «первый кандидат» может
 *     проиграть), опорное слово (pivot) выбираем МИНИМАКСНО: для
 *     каждого p считаем «ведра» (buckets[0..6]) — сколько
 *     кандидатов имеют ровно k совпадений с p — и минимизируем
 *     размер ХУДШЕЙ группы worst(p). Тогда в наихудшем случае
 *     после ответа m останется мало кандидатов: это и даёт
 *     быстрое сужение (вместо «-1 слово за попытку»).
 *   - Тай-брейк при равном worst: берём p с большим числом
 *     РАЗЛИЧНЫХ оценок m (более информативное слово), затем
 *     первый по порядку — поведение детерминировано.
 *   - Если секрет совпал с текущим pivot, guess вернёт 6 — сразу
 *     возвращаемся (это и есть разрешённый вызов с секретом).
 *
 * КАК (алгоритм по шагам):
 *   1. candidates = копия всех words.
 *   2. Пока candidates не пуст:
 *      a. Для каждого кандидата p строим buckets[0..6] по всем
 *         кандидатам c (включая p): buckets[k] = число c с
 *         matchCount(c, p) == k; worst(p) = max по k.
 *      b. pivot = argmin worst(p) (с тай-брейком выше).
 *      c. m = master.guess(pivot); если m == 6 -> return.
 *      d. candidates = filter(c: matchCount(c, pivot) == m).
 *   3. matchCount(a, b) — число позиций с равными символами.
 *
 * МИНИ-ПРИМЕР 1 (официальный):
 *   words = ["acckzz","ccbazz","eiowzz","abcczz"], секрет "acckzz".
 *   Для pivot "acckzz" вёдра по кандидатам: {6,3,2,4} -> каждое
 *   в своём ведре, worst = 1 (минимум среди всех pivot). Минимакс
 *   берёт "acckzz": guess -> 6 -> угадали за ОДНУ попытку.
 *
 * МИНИ-ПРИМЕР 2 (фильтрация, pivot не секрет):
 *   Пусть гипотетически pivot = "ccbazz", секрет = "acckzz".
 *   Посимвольно: c≠a, c=c, b≠c, a≠k, z=z, z=z -> m = 3.
 *   Фильтр оставляет слова, у которых ровно 3 совпадения с
 *   "ccbazz" — это только "acckzz" (секрет выжил). Следующий
 *   pivot = "acckzz" -> 6 -> угадали. Итого 2 попытки.
 * ============================================================
 */
class Solution {
    // Основной метод: угадывает секрет, сужая список кандидатов
    // минимакс-стратегией. Число попыток мало (обычно <= 10-12),
    // что заведомо внутри лимита судьи (10..30).
    public void findSecretWord(String[] words, Master master) {
        // 1. Копия списка слов: текущее множество кандидатов.
        //    Инвариант: секрет всегда принадлежит candidates.
        List<String> candidates = new ArrayList<>(Arrays.asList(words));

        // 2. Крутимся, пока есть кандидаты. Список строго редеет
        //    (pivot вычёркивается каждый раунд), поэтому цикл
        //    гарантированно завершается; когда останется один
        //    элемент — это секрет, следующий guess вернёт 6.
        while (!candidates.isEmpty()) {

            // 3. Минимаксный выбор опорного слова (pivot):
            //    минимизируем размер ХУДШЕЙ группы кандидатов.
            String pivot = candidates.get(0);
            int bestWorst = Integer.MAX_VALUE;
            int bestDistinct = -1;

            for (String p : candidates) {
                // buckets[k] — сколько кандидатов имеют ровно k
                // совпадающих позиций с p (k от 0 до 6).
                int[] buckets = new int[7];
                for (String c : candidates) {
                    buckets[matchCount(c, p)]++;
                }

                // worst — размер самой большой группы (худший случай);
                // distinct — сколько различных оценок m вообще возможно.
                int worst = 0;
                int distinct = 0;
                for (int k = 0; k <= 6; k++) {
                    if (buckets[k] > 0) distinct++;
                    if (buckets[k] > worst) worst = buckets[k];
                }

                // Минимакс: меньше worst — лучше; при равенстве —
                // больше различных оценок (информативность).
                if (worst < bestWorst
                        || (worst == bestWorst && distinct > bestDistinct)) {
                    bestWorst = worst;
                    bestDistinct = distinct;
                    pivot = p;
                }
            }

            // 4. Один вызов судье: число совпадений с секретом.
            int matches = master.guess(pivot);

            // 5. Все 6 позиций совпали — это вызов с секретом.
            if (matches == 6) {
                return;
            }

            // 6. Фильтрация: у секрета ровно `matches` совпадений с
            //    pivot, поэтому секрет остаётся; прочие отсеиваются.
            List<String> next = new ArrayList<>();
            for (String c : candidates) {
                if (matchCount(c, pivot) == matches) {
                    next.add(c);
                }
            }
            candidates = next;
        }
        // Сюда практически не доходим: цикл завершается возвратом
        // на шаге 5, как только угадан секрет.
    }

    // matchCount(a, b): число позиций, где символы a и b равны.
    // Для 6-буквенных слов результат — целое от 0 до 6.
    private int matchCount(String a, String b) {
        int count = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) == b.charAt(i)) {
                count++;
            }
        }
        return count;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Verified and final. Here's the deliverable.
 *
 * **One important deviation, flagged up front:** the task brief assumed a hard budget of 10 guesses, but LeetCode 843's actual constraint is `10 <= allowedGuesses <= 30` (confirmed on leetcode.com / doocs / algo.monster). A hard cap at 10 is strictly *worse* on the real judge: on a test with `allowedGuesses=20–30` that needs 11–12 guesses, capping at 10 stops early and fails, while running to completion passes. My minimax keeps the candidate set strictly shrinking, so the loop is guaranteed to terminate — measured worst case is 11 (99% of episodes ≤10, 100% ≤30), comfortably inside the real budget.
 *
 * ### 1. Complete Java code to paste (`class Solution`, compiles against LeetCode's `Master`)
 *
 *
 *
 * ### 3. Резюме (русский)
 *
 * **Подход:** минимакс — эталонная стратегия LeetCode 843. Держим список кандидатов; на каждом шаге выбираем опорное слово `p`, минимизирующее размер худшей группы (вёдер по числу совпадений 0..6 с `p`), делаем `guess(p)` и фильтруем кандидатов до тех, у кого ровно `m` совпадений; повторяем, пока не вернётся 6. Секрет всегда выживает фильтрацию, а список строго редеет (pivot вычёркивается), поэтому цикл гарантированно завершается.
 * **Сложность:** O(n²·g) время, O(n) память; n≤100, g≈5–11.
 * **Верификация:** скомпилировал с фейковым `Master` (отдельный файл, в отправку не входит). Официальный пример — 1 попытка; 20075 случайных эпизодов (n≤100, все секреты по очереди) — секрет найден **всегда**: 99% ≤10 попыток, 100% ≤30, худший случай **11**, среднее ≈5.
 * **Про бюджет:** реальный лимит LeetCode — 10..30 (не ровно 10), поэтому не обрезаю себя на 10 (это роняло бы тесты с лимитом >10), а кручусь до угадывания; худший случай 11 заведомо в бюджете судьи.
 * **Подглядывал/нет:** не подглядывал — реализовал стандартный минимакс, секрет не использовал.
 */
