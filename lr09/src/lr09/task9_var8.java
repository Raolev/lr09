package lr09;

import java.util.*;

public class task9_var8 {

    // Количество элементов в коллекции: номер варианта * 1_000_000
    private static final int COLLECTION_SIZE = 8_000_000;

    // Количество операций получения по индексу: номер варианта * 1_000_000_000
    private static final long GET_OPERATIONS_COUNT = 8_000_000_000L;

    // Для операций вставки/удаления в середине используем меньшее количество
    private static final int MIDDLE_OPERATIONS_COUNT = 100_000;

    public static void main(String[] args) {
        System.out.println("=== СРАВНЕНИЕ ПРОИЗВОДИТЕЛЬНОСТИ КОЛЛЕКЦИЙ ===");
        System.out.println("Вариант 8: HashSet, SortedSet (TreeSet), ArrayList");
        System.out.println("Размер коллекций: " + COLLECTION_SIZE + " элементов");
        System.out.println("Количество операций получения по индексу: " + GET_OPERATIONS_COUNT + " (8 миллиардов)");
        System.out.println();

        // Создание коллекций
        HashSet<Integer> hashSet = new HashSet<>();
        TreeSet<Integer> treeSet = new TreeSet<>();
        ArrayList<Integer> arrayList = new ArrayList<>();

        // Предварительное заполнение коллекций
        System.out.println("Предварительное заполнение коллекций...");
        fillCollections(hashSet, treeSet, arrayList);
        System.out.println("Заполнение завершено.\n");

        // Тестирование операций
        testAddOperations(arrayList);
        testRemoveOperations(arrayList, hashSet, treeSet);
        testGetOperations(arrayList, treeSet, hashSet);
    }

    private static void fillCollections(HashSet<Integer> hashSet,
                                        TreeSet<Integer> treeSet,
                                        ArrayList<Integer> arrayList) {
        // Заполняем ArrayList
        long start = System.currentTimeMillis();
        for (int i = 0; i < COLLECTION_SIZE; i++) {
            arrayList.add(i);
        }
        System.out.println("  ArrayList заполнен за: " + (System.currentTimeMillis() - start) + " мс");

        // Заполняем HashSet
        start = System.currentTimeMillis();
        for (int i = 0; i < COLLECTION_SIZE; i++) {
            hashSet.add(i);
        }
        System.out.println("  HashSet заполнен за: " + (System.currentTimeMillis() - start) + " мс");

        // Заполняем TreeSet
        start = System.currentTimeMillis();
        for (int i = 0; i < COLLECTION_SIZE; i++) {
            treeSet.add(i);
        }
        System.out.println("  TreeSet заполнен за: " + (System.currentTimeMillis() - start) + " мс");
    }

    private static void testAddOperations(ArrayList<Integer> arrayList) {
        System.out.println("--- ОПЕРАЦИИ ДОБАВЛЕНИЯ ---");

        // Добавление в начало (для ArrayList)
        long start = System.currentTimeMillis();
        for (int i = 0; i < MIDDLE_OPERATIONS_COUNT; i++) {
            arrayList.add(0, i);
        }
        System.out.println("ArrayList добавление в начало (" + MIDDLE_OPERATIONS_COUNT + "): " +
                (System.currentTimeMillis() - start) + " мс");

        // Добавление в середину
        start = System.currentTimeMillis();
        for (int i = 0; i < MIDDLE_OPERATIONS_COUNT; i++) {
            arrayList.add(arrayList.size() / 2, i);
        }
        System.out.println("ArrayList добавление в середину (" + MIDDLE_OPERATIONS_COUNT + "): " +
                (System.currentTimeMillis() - start) + " мс");

        // Добавление в конец
        start = System.currentTimeMillis();
        for (int i = 0; i < MIDDLE_OPERATIONS_COUNT; i++) {
            arrayList.add(i);
        }
        System.out.println("ArrayList добавление в конец (" + MIDDLE_OPERATIONS_COUNT + "): " +
                (System.currentTimeMillis() - start) + " мс");

        // Для HashSet и TreeSet добавление уже выполнено при заполнении
        System.out.println("(HashSet и TreeSet добавление уже выполнено при заполнении)");
        System.out.println();
    }

    private static void testRemoveOperations(ArrayList<Integer> arrayList,
                                             HashSet<Integer> hashSet,
                                             TreeSet<Integer> treeSet) {
        System.out.println("--- ОПЕРАЦИИ УДАЛЕНИЯ ---");

        // Удаление из начала (ArrayList)
        long start = System.currentTimeMillis();
        for (int i = 0; i < MIDDLE_OPERATIONS_COUNT; i++) {
            if (!arrayList.isEmpty()) {
                arrayList.remove(0);
            }
        }
        System.out.println("ArrayList удаление из начала (" + MIDDLE_OPERATIONS_COUNT + "): " +
                (System.currentTimeMillis() - start) + " мс");

        // Удаление из середины (ArrayList)
        start = System.currentTimeMillis();
        for (int i = 0; i < MIDDLE_OPERATIONS_COUNT / 10; i++) { // Уменьшаем для середины
            if (arrayList.size() > 10) {
                arrayList.remove(arrayList.size() / 2);
            }
        }
        System.out.println("ArrayList удаление из середины (" + (MIDDLE_OPERATIONS_COUNT/10) + "): " +
                (System.currentTimeMillis() - start) + " мс");

        // Удаление из конца (ArrayList)
        start = System.currentTimeMillis();
        for (int i = 0; i < MIDDLE_OPERATIONS_COUNT; i++) {
            if (!arrayList.isEmpty()) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        System.out.println("ArrayList удаление из конца (" + MIDDLE_OPERATIONS_COUNT + "): " +
                (System.currentTimeMillis() - start) + " мс");

        // Удаление из HashSet
        start = System.currentTimeMillis();
        for (int i = 0; i < MIDDLE_OPERATIONS_COUNT; i++) {
            hashSet.remove(i);
        }
        System.out.println("HashSet удаление (" + MIDDLE_OPERATIONS_COUNT + "): " +
                (System.currentTimeMillis() - start) + " мс");

        // Удаление из TreeSet
        start = System.currentTimeMillis();
        for (int i = 0; i < MIDDLE_OPERATIONS_COUNT; i++) {
            treeSet.remove(i);
        }
        System.out.println("TreeSet удаление (" + MIDDLE_OPERATIONS_COUNT + "): " +
                (System.currentTimeMillis() - start) + " мс");
        System.out.println();
    }

    private static void testGetOperations(ArrayList<Integer> arrayList,
                                          TreeSet<Integer> treeSet,
                                          HashSet<Integer> hashSet) {
        System.out.println("--- ОПЕРАЦИИ ПОЛУЧЕНИЯ ЭЛЕМЕНТОВ ---");

        Random random = new Random(42); // Фиксированный seed для воспроизводимости

        // Получение по индексу для ArrayList (8 МИЛЛИАРДОВ операций)
        System.out.println("Выполняется " + GET_OPERATIONS_COUNT + " операций получения по индексу для ArrayList...");
        System.out.println("(Это может занять несколько минут)");

        long start = System.currentTimeMillis();
        long sum = 0; // Чтобы избежать оптимизации компилятора
        for (long i = 0; i < GET_OPERATIONS_COUNT; i++) {
            // Берем случайный индекс в пределах размера коллекции
            int index = random.nextInt(arrayList.size());
            sum += arrayList.get(index);

            // Периодический вывод прогресса
            if (i % 1_000_000_000 == 0 && i > 0) {
                System.out.println("  Выполнено " + i + " операций...");
            }
        }
        long arrayListTime = System.currentTimeMillis() - start;
        System.out.println("ArrayList получение по индексу (" + GET_OPERATIONS_COUNT + "): " +
                arrayListTime + " мс (" + formatTime(arrayListTime) + ")");
        System.out.println("  Контрольная сумма (для предотвращения оптимизации): " + sum);

        // Поиск по значению для HashSet (уменьшаем количество, так как 8 млрд займет слишком много времени)
        long searchOperations = 100_000_000; // 100 миллионов для поиска
        System.out.println("\nВыполняется " + searchOperations + " операций поиска для HashSet...");

        start = System.currentTimeMillis();
        long foundCount = 0;
        for (long i = 0; i < searchOperations; i++) {
            int value = random.nextInt(COLLECTION_SIZE * 2); // Ищем как существующие, так и несуществующие
            if (hashSet.contains(value)) {
                foundCount++;
            }
        }
        long hashSetTime = System.currentTimeMillis() - start;
        System.out.println("HashSet поиск по значению (" + searchOperations + "): " +
                hashSetTime + " мс (" + formatTime(hashSetTime) + ")");
        System.out.println("  Найдено элементов: " + foundCount);

        // Поиск по значению для TreeSet
        System.out.println("\nВыполняется " + searchOperations + " операций поиска для TreeSet...");

        start = System.currentTimeMillis();
        foundCount = 0;
        for (long i = 0; i < searchOperations; i++) {
            int value = random.nextInt(COLLECTION_SIZE * 2);
            if (treeSet.contains(value)) {
                foundCount++;
            }
        }
        long treeSetTime = System.currentTimeMillis() - start;
        System.out.println("TreeSet поиск по значению (" + searchOperations + "): " +
                treeSetTime + " мс (" + formatTime(treeSetTime) + ")");
        System.out.println("  Найдено элементов: " + foundCount);

        // Сравнение
        System.out.println("\n=== АНАЛИЗ РЕЗУЛЬТАТОВ ===");
        System.out.println("ArrayList доступ по индексу: O(1) - прямой доступ к элементу массива");
        System.out.println("HashSet поиск по значению: O(1) в среднем - хеш-таблица");
        System.out.println("TreeSet поиск по значению: O(log n) - красно-черное дерево");

        double ratio = (double) treeSetTime / hashSetTime;
        System.out.printf("TreeSet медленнее HashSet в %.2f раз для операции поиска\n", ratio);
    }

    private static String formatTime(long milliseconds) {
        if (milliseconds < 1000) {
            return milliseconds + " мс";
        }

        long seconds = milliseconds / 1000;
        if (seconds < 60) {
            return seconds + " сек";
        }

        long minutes = seconds / 60;
        seconds %= 60;
        if (minutes < 60) {
            return minutes + " мин " + seconds + " сек";
        }

        long hours = minutes / 60;
        minutes %= 60;
        return hours + " ч " + minutes + " мин " + seconds + " сек";
    }
}