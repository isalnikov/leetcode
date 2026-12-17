# LeetCode marathon — progress summary / сводка прогресса

Method / Метод: orchestrator (browser) → 2 solver subagents (`aigw-prod/qwen4-multilingual` + `aigw-prod/local-deepseek-v4.1-flash`) → arbiter → Java → Run→Submit on leetcode.com → commit solution + bilingual report.

Branch: `ghostline-java`. Language: Java. Code comments: Russian. Peeked: 0.

| # | Problem | Verdict | Winning model |
|---|---------|---------|---------------|
| 5 | Longest Palindromic Substring | Accepted (0 ms) | local-deepseek (Manacher O(n)) |
| 6 | Zigzag Conversion | Accepted | local-deepseek (cycle O(n)) |
| 7 | Reverse Integer | Accepted | local-deepseek (overflow pre-check) |
| 8 | String to Integer (atoi) | Accepted | local-deepseek (no-long precheck) |
| 10 | Regular Expression Matching | Accepted | local-deepseek (DP O(mn)) |
| 11 | Container With Most Water | Accepted | qwen4 (two-pointer) |
| 15 | 3Sum | Accepted | local-deepseek (sort+two pointers) |
| 16 | 3Sum Closest | Accepted | local-deepseek |
| 17 | Letter Combinations of a Phone Number | Accepted | local-deepseek (backtracking) |
| 18 | 4Sum | Accepted | local-deepseek (O(n^3), long) |
| 19 | Remove Nth Node From End of List | Accepted | local-deepseek (two-pointer) |
| 22 | Generate Parentheses | Accepted | local-deepseek (backtracking) |
| 23 | Merge k Sorted Lists | Accepted | local-deepseek (PriorityQueue) |
| 24 | Swap Nodes in Pairs | Accepted | local-deepseek (dummy + rewiring) |
| 25 | Reverse Nodes in k-Group | Accepted | local-deepseek (in-place O(1)) |
| 28 | Find the Index of the First Occurrence in a String | Accepted | local-deepseek (KMP) |

**Accepted: 16.** Solutions in `Leetcode/src/main/java/com/isalnikov/leetcode/`; per-problem reports `reports/00NN-*.md`; journal `reports/JOURNAL.md`.

Note / Примечание: target was 100 problems in 5h; each problem costs minutes of orchestration (2 models + arbiter + browser Run/Submit + commit), so the achievable count in this window is far below 100. No solution peeked.
