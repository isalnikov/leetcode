/*
 * Alternative solution by qwen4-multilingual (LeetCode 355. design-twitter).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56d708d0ffegkSydmdywU4ntS (LC355 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
import java.util.*;

/*
 * LeetCode 355. Design Twitter (Medium)
 *
 * Задача: спроектировать «твиттер»: публиковать твиты, подписываться/отписываться,
 * отдавать 10 самых СВЕЖИХ твитов пользователя + тех, на кого он подписан
 * (новые FIRST). Сам пользователь «подписан» на себя неявно — его твиты всегда в ленте.
 *
 * Идея: каждому твиту ставим монотонный таймстемп (инкрементальный счётчик),
 * поэтому «свежесть» = больший таймстемп, и лента — это просто сортировка
 * всех твитов участвующих пользователей по убыванию времени и взятие первых 10.
 * Альтернатива — k-way merge: списки твитов уже хронологичны, можно кинуть
 * «хвосты» в max-heap и делать poll/push; здесь дешевле по коду — сортировка.
 */
class Twitter {

    // userId -> твиты вида [tweetId, timestamp], в хронологическом порядке (добавляем в конец)
    private final Map<Integer, List<int[]>> tweets = new HashMap<>();

    // userId -> множество тех, на кого он подписан (включая себя: самоследование неявное)
    private final Map<Integer, Set<Integer>> following = new HashMap<>();

    // глобальный монотонный счётчик времени: каждый новый твит строго «новее»
    private int time = 0;

    public Twitter() { }

    public void postTweet(int userId, int tweetId) {
        // пользователь, опубликовавший твит, автоматически «подписан» на себя
        following.computeIfAbsent(userId, k -> new HashSet<>()).add(userId);
        // просто дописываем [tweetId, time++] в конец его списка
        tweets.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[]{tweetId, time++});
    }

    public List<Integer> getNewsFeed(int userId) {
        // гарантируем наличие множества подписок (хотя бы «сам на себя»)
        Set<Integer> feed = following.computeIfAbsent(userId, k -> new HashSet<>());

        // собираем ВСЕ твиты пользователя + его фолловингов (дубликаты userId в сет не попадут)
        List<int[]> all = new ArrayList<>();
        for (int uid : feed) {
            List<int[]> t = tweets.get(uid);
            if (t != null) all.addAll(t);
        }

        // максимум — по таймстемпу (аналог max-heap c компаратором (a,b) -> b[0]-a[0])
        all.sort((a, b) -> Integer.compare(b[1], a[1]));

        // берём 10 самых свежих id, новые первыми
        List<Integer> res = new ArrayList<>(10);
        for (int i = 0; i < all.size() && res.size() < 10; i++) {
            res.add(all.get(i)[0]);
        }
        return res;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return; // самоследование и так есть, не мусорим
        following.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> s = following.get(followerId);
        // remove(followeeId) для себя ничего не сломает: в follow() его и не добавили
        if (s != null) s.remove(followeeId);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Итог (по-русски):**
 * - Храню твиты как `Map<Integer, List<int[]>[tweetId, timestamp]>` с глобальным счётчиком времени, подписки — `Map<Integer, Set<Integer>>`, где самоследование (userId →userId) проставляется при `postTweet`/`getNewsFeed`, а `follow` его дублировать не даёт.
 * - `getNewsFeed` собирает твиты всех участников ленты, сортирует по таймстемпу убыв и берёт первые 10 — корректно, новые первыми.
 * - Сложность: `postTweet`/`follow`/`unfollow` — O(1); `getNewsFeed` — O(M log M), где M — суммарное число твитов userId + фолловингов (можно k-way merge за O(N log F), но при лимитах задачи это избыточно).
 * - Приём классический (монотонный таймстемп + сортировка/heap-слияние), без подглядываний; код самодостаточен, одним верхним уровнем `class Twitter`.
 */
