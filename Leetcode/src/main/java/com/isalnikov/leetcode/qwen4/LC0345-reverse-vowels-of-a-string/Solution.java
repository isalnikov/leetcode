/*
 * Alternative solution by qwen4-multilingual (LeetCode 345. reverse-vowels-of-a-string).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d56dfefe2ffe1rGKrjeLEY9n4Y (LC345 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 345: перевернуть только гласные в строке, согласные сдвинуть нельзя.
    // Идея: два указателя — левый идёт слева, правый справа; находим пару гласных
    // и меняем их местами, остальные символы пропускаем.
    public String reverseVowels(String s) {
        java.util.Set<Character> vowels = new java.util.HashSet<>(
                java.util.List.of('a','e','i','o','u','A','E','I','O','U'));
        char[] a = s.toCharArray();
        int l = 0, r = a.length - 1;
        while (l < r) {
            if (!vowels.contains(a[l])) {
                l++;            // левый не гласная — шаг вправо
            } else if (!vowels.contains(a[r])) {
                r--;            // правый не гласная — шаг влево
            } else {
                char t = a[l];  // нашли пару гласных — меняем
                a[l] = a[r];
                a[r] = t;
                l++;
                r--;
            }
        }
        return new String(a);
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:** Классический метод двух указателей: `l` и `r` сходятся навстречу, меняя местами только гласные из фиксированного набора. Сложность — время O(n), доп. память O(1) (множество константного размера + char[]). Это стандартная известная техника (two pointers), без подглядываний.
 */
