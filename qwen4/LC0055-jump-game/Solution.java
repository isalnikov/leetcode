/*
 * Alternative solution by qwen4-multilingual (LeetCode 55. jump-game).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d7a44227cffeTxm4qK5UbE5iRf (LC55 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
class Solution {
    // Задача 55 "Jump Game": можно ли добраться до последнего индекса,
    // если nums[i] — максимальная длина прыжка из позиции i.
    //
    // Жадный подход: храним reach — самый дальний достижимый индекс.
    // Идём слева направо; если i > reach, значит позицию i (и всё дальше)
    // достичь нельзя → false. Иначе расширяем reach = max(reach, i + nums[i]).
    //
    // Сложность: время O(n), память O(1).
    public boolean canJump(int[] nums) {
        int reach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > reach) return false;          // до этой позиции не допрыгнуть
            reach = Math.max(reach, i + nums[i]); // обновляем дальность прыжка
        }
        return true;
    }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * **Резюме:**
 * - Классический жадный алгоритм: один проход, поддерживаем максимальный достижимый индекс `reach`.
 * - Если текущий индекс `i` оказался за пределами `reach` — путь заблокирован, возвращаем `false`.
 * - Дойдя до конца, гарантированно достижим и последний индекс → `true`.
 * - Сложность: время O(n), память O(1).
 * - Известный стандартный приём для этой задачи (LeetCode 55), без подсказок/подглядываний.
 */
