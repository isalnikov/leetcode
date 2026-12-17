# LeetCode — метрики по задачам (модель / время / токены)

По каждой задаче — два субагента-решателя (qwen4-multilingual и local-deepseek-v4.1-flash). «Победитель» — выбранный арбитром. Токены = input+output+reasoning сессии субагента (source: opencode `session_v2`).

| # | Problem | Winner | Winner time, s | Winner tokens | Loser time, s | Loser tokens |
|---|---------|--------|---------------:|--------------:|--------------:|-------------:|
| 5 | longest-palindromic-substring | deepseek | 18.0 | 93314 | 5.5 | 45351 |
| 6 | zigzag-conversion | deepseek | 13.3 | 46853 | 3.4 | 45196 |
| 7 | reverse-integer | deepseek | 9.0 | 46332 | 5.1 | 45301 |
| 8 | string-to-integer-atoi | deepseek | 6.7 | 46180 | 3.6 | 45269 |
| 10 | regular-expression-matching | deepseek | 19.2 | 93875 | 8.9 | 46148 |
| 11 | container-with-most-water | qwen4 | 2.8 | 45083 | 4.2 | 45853 |
| 15 | 3sum | deepseek | 8.2 | 46394 | 4.0 | 45318 |
| 16 | 3sum-closest | deepseek | 20.2 | 92990 | 5.7 | 45223 |
| 17 | letter-combinations-phone | deepseek | 7.7 | 46268 | 4.3 | 45218 |
| 18 | 4sum | deepseek | 24.8 | 188745 | 7.5 | 46076 |
| 19 | remove-nth-node-from-end | deepseek | 7.5 | 46325 | 3.0 | 45079 |
| 22 | generate-parentheses | deepseek | 7.2 | 46031 | 3.7 | 45152 |
| 23 | merge-k-sorted-lists | deepseek | 7.0 | 46109 | 4.4 | 45239 |
| 24 | swap-nodes-in-pairs | deepseek | 7.9 | 46213 | 3.1 | 45111 |
| 25 | reverse-nodes-in-k-group | deepseek | 19.8 | 47749 | 21.3 | 140238 |
| 28 | find-index-first-occurrence | deepseek | 9.5 | 46466 | 4.1 | 45220 |
| 29 | divide-two-integers | qwen4 | 4.4 | 45320 | 15.2 | 139095 |
| 30 | substring-concatenation-all-words | deepseek | 10.4 | 46339 | 5.9 | 45622 |
| 31 | 31 | None | - | - | 4.9 | 45407 |

Суммарно токенов: qwen4 = 956571, local-deepseek = 1257213, всего = 2213784.
Note: time = (time_updated - time_created) сессии субагента; tokens = input+output+reasoning.
