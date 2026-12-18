# LeetCode — метрики по задачам (модель / время / токены)

По каждой задаче — два субагента-решателя (`aigw-prod/qwen4-multilingual` и `aigw-prod/local-deepseek-v4.1-flash`). «Победитель» — выбранный арбитром. Токены = input+output+reasoning сессии субагента (source: opencode `session_v2`).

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
| 31 | next-permutation | deepseek | 6.5 | 46082 | 4.9 | 45407 |
| 32 | longest-valid-parentheses | deepseek | 7.0 | 45871 | 3.2 | 45097 |
| 33 | search-in-rotated-sorted-array | deepseek | 15.3 | 93670 | 12.3 | 136823 |
| 34 | find-first-and-last-position | deepseek | 6.1 | 46112 | 4.1 | 45280 |
| 36 | valid-sudoku | deepseek | 7.1 | 46178 | 4.1 | 45254 |
| 37 | sudoku-solver | qwen4 | 78.5 | 824272 | 15.0 | 47137 |
| 38 | count-and-say | deepseek | 5.7 | 45933 | 6.1 | 45188 |
| 39 | combination-sum | qwen4 | 3.9 | 45318 | 7.9 | 46339 |
| 40 | combination-sum-ii | deepseek | 10.9 | 46694 | 3.4 | 45205 |
| 41 | first-missing-positive | deepseek | 7.0 | 46175 | 3.5 | 45141 |
| 42 | trapping-rain-water | deepseek | 7.0 | 46180 | 4.2 | 45227 |
| 43 | multiply-strings | deepseek | 6.9 | 46175 | 4.3 | 45374 |
| 44 | wildcard-matching | deepseek | 9.2 | 46519 | 4.2 | 45344 |
| 45 | jump-game-ii | deepseek | 8.4 | 46393 | 3.3 | 45151 |
| 46 | permutations | deepseek | 5.8 | 46062 | 3.4 | 45209 |
| 47 | permutations-ii | deepseek | 5.5 | 46004 | 5.3 | 45389 |
| 48 | rotate-image | deepseek | 5.1 | 45942 | 3.5 | 45223 |
| 49 | group-anagrams | deepseek | 4.8 | 45940 | 14.4 | 90718 |
| 50 | powx-n | deepseek | 7.0 | 46075 | 6.3 | 45123 |
| 51 | n-queens | deepseek | 14.9 | 93193 | 4.8 | 45454 |
| 52 | n-queens-ii | deepseek | 7.9 | 46293 | 4.1 | 45303 |
| 53 | maximum-subarray | deepseek | 5.3 | 45905 | 2.7 | 45042 |
| 54 | spiral-matrix | deepseek | 25.9 | 142449 | 6.9 | 45311 |
| 55 | jump-game | deepseek | 3.5 | 45767 | 2.9 | 45015 |
| 56 | merge-intervals | deepseek | 8.0 | 46351 | 3.9 | 45215 |
| 57 | insert-interval | deepseek | 8.4 | 46443 | 4.1 | 45388 |
| 58 | length-of-last-word | deepseek | 3.8 | 45769 | 2.3 | 44970 |
| 59 | spiral-matrix-ii | deepseek | 5.3 | 45946 | 3.1 | 45122 |
| 60 | permutation-sequence | deepseek | 6.9 | 46224 | 3.9 | 45245 |
| 61 | rotate-list | deepseek | 6.7 | 46177 | 3.6 | 45187 |
| 62 | unique-paths | deepseek | 4.3 | 45871 | 5.0 | 45138 |
| 63 | unique-paths-ii | deepseek | 15.5 | 93529 | 6.3 | 45217 |
| 64 | minimum-path-sum | deepseek | 5.1 | 45976 | 3.6 | 45273 |
| 65 | valid-number | qwen4 | 11.3 | 46939 | 7.9 | 46414 |
| 66 | plus-one | deepseek | 14.9 | 92865 | 3.0 | 45161 |
| 67 | add-binary | deepseek | 4.9 | 45895 | 3.6 | 45143 |
| 68 | text-justification | deepseek | 22.5 | 94075 | 10.8 | 91575 |
| 69 | sqrtx | deepseek | 8.7 | 46167 | 4.3 | 45180 |
| 70 | climbing-stairs | deepseek | 8.0 | 45840 | 7.3 | 45029 |
| 71 | simplify-path | deepseek | 20.0 | 92922 | 6.3 | 45449 |
| 72 | edit-distance | deepseek | 9.1 | 46423 | 7.9 | 45300 |
| 73 | set-matrix-zeroes | deepseek | 27.3 | 142714 | 6.2 | 45668 |
| 74 | search-a-2d-matrix | deepseek | 8.0 | 45952 | 4.0 | 45139 |
| 75 | sort-colors | deepseek | 6.9 | 46124 | 4.2 | 45230 |
| 76 | minimum-window-substring | deepseek | 6.6 | 46085 | 17.4 | 136299 |
| 77 | combinations | deepseek | 7.0 | 46162 | 5.2 | 45305 |
| 78 | subsets | deepseek | 7.2 | 45974 | 5.9 | 45068 |
| 79 | word-search | deepseek | 8.8 | 46346 | 8.1 | 45399 |
| 80 | remove-duplicates-sorted-array-ii | deepseek | 9.3 | 46328 | 3.9 | 45008 |
| 81 | search-in-rotated-sorted-array-ii | deepseek | 10.9 | 46708 | 6.9 | 45226 |
| 82 | remove-duplicates-sorted-list-ii | deepseek | 8.1 | 46257 | 5.0 | 45059 |
| 83 | remove-duplicates-sorted-list | deepseek | 4.6 | 45880 | 2.9 | 45092 |
| 84 | largest-rectangle-in-histogram | deepseek | 12.7 | 46646 | 5.6 | 45138 |
| 85 | maximal-rectangle | deepseek | 22.1 | 141535 | 6.2 | 45490 |
| 86 | partition-list | deepseek | 10.3 | 46579 | 3.8 | 45181 |
| 87 | scramble-string | deepseek | 9.0 | 46473 | 10.1 | 46552 |
| 88 | merge-sorted-array | deepseek | 5.9 | 46053 | 3.3 | 45136 |
| 89 | gray-code | deepseek | 5.2 | 45855 | 6.2 | 45078 |
| 90 | subsets-ii | deepseek | 5.9 | 46075 | 3.8 | 45241 |
| 91 | decode-ways | deepseek | 7.2 | 46184 | 3.8 | 45256 |
| 92 | reverse-linked-list-ii | deepseek | 7.4 | 46245 | 4.0 | 45268 |
| 93 | restore-ip-addresses | deepseek | 17.0 | 93761 | 29.5 | 99503 |
| 94 | binary-tree-inorder-traversal | deepseek | 5.1 | 45968 | 2.9 | 45108 |
| 95 | unique-binary-search-trees-ii | deepseek | 10.1 | 46470 | 8.9 | 90601 |
| 96 | unique-binary-search-trees | deepseek | 6.4 | 46078 | 3.3 | 45074 |
| 97 | interleaving-string | deepseek | 19.3 | 94171 | 14.6 | 138046 |
| 98 | validate-binary-search-tree | deepseek | 6.3 | 46099 | 3.7 | 45181 |
| 99 | recover-binary-search-tree | deepseek | 11.1 | 46719 | 4.8 | 45317 |
| 100 | same-tree | deepseek | 5.7 | 46010 | 4.1 | 45182 |

Суммарно токенов субагентов: qwen4 = 5280408, local-deepseek = 5064557, всего = 10344965.
Time = (time_updated - time_created) сессии субагента; tokens = input+output+reasoning.
