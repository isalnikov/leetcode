/**
 * LeetCode 355 — Design Twitter (Medium, интерактивная).
 * https://leetcode.com/problems/design-twitter/
 * Accepted (Java). Arbiter: ничья (оба корректны) → кандидат B (max-heap).
 */
package com.isalnikov.leetcode.deepseek;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class TwitterLC355 {

    /**
     * Задача: посты, подписки, лента из 10 самых свежих твитов (+self неявно).
     *
     * Инсайт: tweets userId→[ts,tweetId]; following userId→set;
     * getNewsFeed = max-heap по ts, топ-10.
     */
    public static class Twitter {
        private int time = 0;
        private final Map<Integer, List<int[]>> tweets = new HashMap<>();
        private final Map<Integer, Set<Integer>> following = new HashMap<>();

        public void postTweet(int userId, int tweetId) {
            tweets.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[]{time++, tweetId});
        }

        public List<Integer> getNewsFeed(int userId) {
            Set<Integer> users = new HashSet<>(following.getOrDefault(userId, Collections.emptySet()));
            users.add(userId);
            PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
            for (int u : users) {
                List<int[]> list = tweets.get(u);
                if (list == null) continue;
                for (int[] tweet : list) maxHeap.offer(tweet);
            }
            List<Integer> result = new ArrayList<>(10);
            while (!maxHeap.isEmpty() && result.size() < 10) result.add(maxHeap.poll()[1]);
            return result;
        }

        public void follow(int followerId, int followeeId) {
            following.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
        }

        public void unfollow(int followerId, int followeeId) {
            if (followerId == followeeId) return;
            Set<Integer> set = following.get(followerId);
            if (set != null) set.remove(followeeId);
        }
    }
}
