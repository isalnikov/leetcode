/*
 * Alternative solution by qwen4-multilingual (LeetCode 284. peeking-iterator).
 * Archived in separate branch ghostline-java-qwen4; original submission language: Java.
 * Source: qwen4 subagent session ses_d578d28ccffedXjTnbTXxVdZ6k (LC284 solve qwen4).
 * Code and reasoning below are by qwen4-multilingual; do not edit unless noted.
 */
// Задача 284: PeekingIterator — итератор, который умеет peek() —
// посмотреть следующий элемент, НЕ сдвигаясь с него.
// Идея: буферизация. Конструктор сразу вытаскивает из исходного итератора
// первый элемент в кэш (cached). peek() отдаёт кэш; next() отдаёт кэш
// и тут же подгружает из итератора СЛЕДУЮЩИЙ элемент — буфер не теряется.
// Флаг hasCached отделяет «кэш == null» от «кэша нет» (элемент может быть null
// только по концу; для целых числа надёжнее отдельный флаг).
// Сложность: все операции O(1) по времени и O(1) по памяти
// (по одному буферному элементу).
import java.util.Iterator; // на LeetCode не нужен, там Iterator уже объявлен

class PeekingIterator implements Iterator<Integer> {
    private Iterator<Integer> it;
    private Integer cached;      // буфер следующего элемента
    private boolean hasCached;   // есть ли буфер (конец итератора)

    public PeekingIterator(Iterator<Integer> iterator) {
        this.it = iterator;
        // сразу кладём первый элемент в буфер
        if (it.hasNext()) { cached = it.next(); hasCached = true; }
    }

    // вернём следующий элемент, не продвигая итератор
    public Integer peek() { return cached; }

    @Override
    public Integer next() {
        Integer ret = cached;
        // подгружаем в буфер СЛЕДУЮЩИЙ элемент, иначе буфер «потеряется»
        if (it.hasNext()) { cached = it.next(); hasCached = true; }
        else { cached = null; hasCached = false; }
        return ret;
    }

    @Override
    public boolean hasNext() { return hasCached; }
}

/*
 * ==================== РАССУЖДЕНИЯ И ВЫВОДЫ qwen4 ====================
 *
 * Проверил локально (компиляция + тест-сценарий LeetCode): `ALL OK`.
 *
 *
 *
 * Резюме (по-русски):
 * - Классический приём — один буферный элемент (peek-кэш), загружаемый в конструкторе и обновляемый в `next()`.
 * - `peek()`/`hasNext()` — O(1), `next()` — O(1), память O(1).
 * - Ключевой нюанс (подсказка из условия учтена): наивная версия без перезагрузки кэша в `next()` ломает последовательность; флаг `hasCached` корректно отличает «конец» от `null`.
 * - Known technique: стандартная буферизация/ленивый предпросмотр; не подглядывал — вывел сам.
 */
