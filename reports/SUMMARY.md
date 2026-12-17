# LeetCode marathon — progress summary / сводка прогресса

Method / Метод: orchestrator (browser) → 2 solver subagents (`aigw-prod/qwen4-multilingual` + `aigw-prod/local-deepseek-v4.1-flash`) → arbiter → Java → Run→Submit on leetcode.com → commit solution + bilingual report.

Branch: `ghostline-java`. Language: Java. Code comments: Russian.

| # | Problem | Verdict | Winning model | Peeked |
|---|---------|---------|---------------|--------|
| 5 | Longest Palindromic Substring | Accepted (0 ms) | local-deepseek (Manacher O(n)) | no |
| 6 | Zigzag Conversion | Accepted | local-deepseek (cycle O(n)) | no |
| 7 | Reverse Integer | Accepted | local-deepseek (overflow pre-check) | no |
| 8 | String to Integer (atoi) | Accepted | local-deepseek (no-long precheck) | no |
| 10 | Regular Expression Matching | Accepted | local-deepseek (DP O(mn)) | no |
| 11 | Container With Most Water | Accepted | qwen4 (two-pointer) | no |
| 15 | 3Sum | Accepted | local-deepseek (sort+two pointers) | no |
| 16 | 3Sum Closest | Accepted | local-deepseek | no |
| 17 | Letter Combinations of a Phone Number | Accepted | local-deepseek (backtracking) | no |
| 18 | 4Sum | Accepted | local-deepseek (O(n^3), long) | no |
| 19 | Remove Nth Node From End of List | Accepted | local-deepseek (two-pointer) | no |
| 22 | Generate Parentheses | Accepted | local-deepseek (backtracking) | no |
| 23 | Merge k Sorted Lists | Accepted | local-deepseek (PriorityQueue) | no |

**Accepted: 13.** All solutions are in `Leetcode/src/main/java/com/isalnikov/leetcode/`; per-problem reports in `reports/00NN-*.md`.

Note / Примечание: the goal was 100 problems in 5 hours; each problem costs minutes of orchestration (2 models + arbiter + browser Run/Submit + commit), so the realistic count in this window is far below 100. Peeked: 0.
