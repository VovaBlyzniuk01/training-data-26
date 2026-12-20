import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Клас BasicDataOperationsUsingMap реалізує операції з колекціями типу Map для зберігання пар ключ-значення.
 *
 * <p>Ключ - record {@link Sunflower} з характеристиками соняшника, значення - фермерське господарство.</p>
 */
public class BasicDataOperationsUsingMap {
    private static final Sunflower KEY_TO_SEARCH_AND_DELETE = new Sunflower("Дракон", 190);
    private static final Sunflower KEY_TO_ADD = new Sunflower("Антей", 195);

    private static final String VALUE_TO_SEARCH_AND_DELETE = "Колос";
    private static final String VALUE_TO_ADD = "Врожай";

    /**
     * Компаратор для сортування Map.Entry за значеннями String (фермерським господарством).
     */
    private static final Comparator<Map.Entry<Sunflower, String>> CUSTOM_COMPARATOR = Map.Entry.comparingByValue();

    private HashMap<Sunflower, String> hashMap;
    private LinkedHashMap<Sunflower, String> linkedHashMap;
    private boolean linkedHashMapSorted = false;

    /**
     * Record Sunflower зберігає характеристики соняшника: сорт (variety) і висоту, см (height).
     *
     * @param variety сорт соняшника, наприклад "Ясон"
     * @param height висота рослини, см
     */
    public record Sunflower(String variety, Integer height) implements Comparable<Sunflower> {

        public Sunflower {
            Objects.requireNonNull(variety, "variety не може бути null");
            Objects.requireNonNull(height, "height не може бути null");
        }

        /**
         * Порівнює цей соняшник з іншим для визначення природного порядку сортування.
         *
         * <p>Критерій порівняння: сорт (variety) за зростанням, а для однакових сортів - висота (height) за зростанням.</p>
         */
        @Override
        public int compareTo(Sunflower other) {
            int varietyComparison = this.variety.compareTo(other.variety);
            if (varietyComparison != 0) {
                return varietyComparison;
            }
            return this.height.compareTo(other.height);
        }

        @Override
        public String toString() {
            return "Sunflower{variety='" + variety + "', height=" + height + ", hashCode=" + hashCode() + "}";
        }
    }

    /**
     * Конструктор, який ініціалізує об'єкт готовими даними.
     */
    BasicDataOperationsUsingMap(HashMap<Sunflower, String> hashMap, LinkedHashMap<Sunflower, String> linkedHashMap) {
        this.hashMap = hashMap;
        this.linkedHashMap = linkedHashMap;
    }

    /**
     * Виконує комплекс операцій з HashMap і LinkedHashMap.
     */
    public void executeDataOperations() {
        // Спочатку працюємо з HashMap
        System.out.println("========= Операції з HashMap =========");
        System.out.println("Початковий розмір HashMap: " + hashMap.size());

        findByKeyInHashMap();
        findByValueInHashMap();
        findMinMaxKeyInHashMap();

        printHashMap();
        sortHashMap();
        printHashMap();

        findByKeyInHashMap();
        findByValueInHashMap();
        findMinMaxKeyInHashMap();

        addEntryToHashMap();

        removeByKeyFromHashMap();
        removeByValueFromHashMap();

        System.out.println("Кінцевий розмір HashMap: " + hashMap.size());

        // Потім обробляємо LinkedHashMap
        System.out.println("\n\n========= Операції з LinkedHashMap =========");
        System.out.println("Початковий розмір LinkedHashMap: " + linkedHashMap.size());

        findByKeyInLinkedHashMap();
        findByValueInLinkedHashMap();
        findMinMaxKeyInLinkedHashMap();

        printLinkedHashMap();
        sortLinkedHashMap();
        printLinkedHashMap();

        findByKeyInLinkedHashMap();
        findByValueInLinkedHashMap();
        findMinMaxKeyInLinkedHashMap();

        addEntryToLinkedHashMap();

        removeByKeyFromLinkedHashMap();
        removeByValueFromLinkedHashMap();

        System.out.println("Кінцевий розмір LinkedHashMap: " + linkedHashMap.size());
    }

    // ===== Методи для HashMap =====

    private void printHashMap() {
        System.out.println("\n=== Пари ключ-значення в HashMap ===");
        long timeStart = System.nanoTime();

        for (Map.Entry<Sunflower, String> entry : hashMap.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        PerformanceTracker.displayOperationTime(timeStart, "виведення пар ключ-значення в HashMap");
    }

    private void sortHashMap() {
        long timeStart = System.nanoTime();

        List<Sunflower> sortedKeys = new ArrayList<>(hashMap.keySet());
        Collections.sort(sortedKeys);

        HashMap<Sunflower, String> sortedHashMap = new HashMap<>();
        for (Sunflower key : sortedKeys) {
            sortedHashMap.put(key, hashMap.get(key));
        }

        hashMap = sortedHashMap;

        PerformanceTracker.displayOperationTime(timeStart, "сортування HashMap за ключами");
    }

    void findByKeyInHashMap() {
        long timeStart = System.nanoTime();

        boolean found = hashMap.containsKey(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "пошук за ключем в HashMap");

        if (found) {
            String value = hashMap.get(KEY_TO_SEARCH_AND_DELETE);
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' знайдено. Фермерське господарство: " + value);
        } else {
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' відсутній в HashMap.");
        }
    }

    void findByValueInHashMap() {
        long timeStart = System.nanoTime();

        List<Map.Entry<Sunflower, String>> entries = new ArrayList<>(hashMap.entrySet());
        Collections.sort(entries, CUSTOM_COMPARATOR);

        Map.Entry<Sunflower, String> searchEntry = new AbstractMap.SimpleEntry<>(null, VALUE_TO_SEARCH_AND_DELETE);

        int position = Collections.binarySearch(entries, searchEntry, CUSTOM_COMPARATOR);

        PerformanceTracker.displayOperationTime(timeStart, "бінарний пошук за значенням в HashMap");

        if (position >= 0) {
            Map.Entry<Sunflower, String> foundEntry = entries.get(position);
            System.out.println("Фермерське господарство '" + VALUE_TO_SEARCH_AND_DELETE + "' знайдено. Соняшник: " + foundEntry.getKey());
        } else {
            System.out.println("Фермерське господарство '" + VALUE_TO_SEARCH_AND_DELETE + "' відсутнє в HashMap.");
        }
    }

    void findMinMaxKeyInHashMap() {
        if (hashMap.isEmpty()) {
            System.out.println("HashMap порожня: найменшого й найбільшого ключа немає.");
            return;
        }

        long timeStart = System.nanoTime();

        Sunflower minKey = Collections.min(hashMap.keySet());
        Sunflower maxKey = Collections.max(hashMap.keySet());

        PerformanceTracker.displayOperationTime(timeStart, "визначення найменшого й найбільшого ключа в HashMap");

        System.out.println("Найменший ключ: " + minKey + ", найбільший ключ: " + maxKey);
    }

    void addEntryToHashMap() {
        long timeStart = System.nanoTime();

        hashMap.put(KEY_TO_ADD, VALUE_TO_ADD);

        PerformanceTracker.displayOperationTime(timeStart, "додавання запису до HashMap");

        System.out.println("Додано новий запис: соняшник='" + KEY_TO_ADD + "', фермерське господарство='" + VALUE_TO_ADD + "'");
    }

    void removeByKeyFromHashMap() {
        long timeStart = System.nanoTime();

        String removedValue = hashMap.remove(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "видалення за ключем з HashMap");

        if (removedValue != null) {
            System.out.println("Видалено запис з ключем '" + KEY_TO_SEARCH_AND_DELETE + "'. Фермерське господарство було: " + removedValue);
        } else {
            System.out.println("Ключ '" + KEY_TO_SEARCH_AND_DELETE + "' не знайдено для видалення.");
        }
    }

    void removeByValueFromHashMap() {
        long timeStart = System.nanoTime();

        List<Sunflower> keysToRemove = new ArrayList<>();
        for (Map.Entry<Sunflower, String> entry : hashMap.entrySet()) {
            if (VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue())) {
                keysToRemove.add(entry.getKey());
            }
        }

        for (Sunflower key : keysToRemove) {
            hashMap.remove(key);
        }

        PerformanceTracker.displayOperationTime(timeStart, "видалення за значенням з HashMap");

        System.out.println("Видалено " + keysToRemove.size() + " записів з фермерським господарством '" + VALUE_TO_SEARCH_AND_DELETE + "'");
    }

    // ===== Методи для LinkedHashMap =====

    private void printLinkedHashMap() {
        System.out.println("\n=== Пари ключ-значення в LinkedHashMap ===");
        long timeStart = System.nanoTime();

        for (Map.Entry<Sunflower, String> entry : linkedHashMap.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        PerformanceTracker.displayOperationTime(timeStart, "виведення пар ключ-значення в LinkedHashMap");
    }

    private void sortLinkedHashMap() {
        long timeStart = System.nanoTime();

        List<Sunflower> sortedKeys = new ArrayList<>(linkedHashMap.keySet());
        Collections.sort(sortedKeys);

        LinkedHashMap<Sunflower, String> sortedLinkedHashMap = new LinkedHashMap<>();
        for (Sunflower key : sortedKeys) {
            sortedLinkedHashMap.put(key, linkedHashMap.get(key));
        }

        linkedHashMap = sortedLinkedHashMap;
        linkedHashMapSorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування LinkedHashMap за ключами");
    }

    void findByKeyInLinkedHashMap() {
        long timeStart = System.nanoTime();

        boolean found = linkedHashMap.containsKey(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "пошук за ключем в LinkedHashMap");

        if (found) {
            String value = linkedHashMap.get(KEY_TO_SEARCH_AND_DELETE);
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' знайдено. Фермерське господарство: " + value);
        } else {
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' відсутній в LinkedHashMap.");
        }
    }

    void findByValueInLinkedHashMap() {
        long timeStart = System.nanoTime();

        List<Map.Entry<Sunflower, String>> entries = new ArrayList<>(linkedHashMap.entrySet());
        Collections.sort(entries, CUSTOM_COMPARATOR);

        Map.Entry<Sunflower, String> searchEntry = new AbstractMap.SimpleEntry<>(null, VALUE_TO_SEARCH_AND_DELETE);

        int position = Collections.binarySearch(entries, searchEntry, CUSTOM_COMPARATOR);

        PerformanceTracker.displayOperationTime(timeStart, "бінарний пошук за значенням в LinkedHashMap");

        if (position >= 0) {
            Map.Entry<Sunflower, String> foundEntry = entries.get(position);
            System.out.println("Фермерське господарство '" + VALUE_TO_SEARCH_AND_DELETE + "' знайдено. Соняшник: " + foundEntry.getKey());
        } else {
            System.out.println("Фермерське господарство '" + VALUE_TO_SEARCH_AND_DELETE + "' відсутнє в LinkedHashMap.");
        }
    }

    void findMinMaxKeyInLinkedHashMap() {
        if (linkedHashMap.isEmpty()) {
            System.out.println("LinkedHashMap порожня: найменшого й найбільшого ключа немає.");
            return;
        }

        long timeStart = System.nanoTime();

        Sunflower minKey;
        Sunflower maxKey;
        if (linkedHashMapSorted) {
            // Порядок додавання збігається з порядком ключів - перебір не потрібен
            minKey = linkedHashMap.firstEntry().getKey();
            maxKey = linkedHashMap.lastEntry().getKey();
        } else {
            // Порядок додавання не пов'язаний з compareTo() - потрібен перебір
            minKey = Collections.min(linkedHashMap.keySet());
            maxKey = Collections.max(linkedHashMap.keySet());
        }

        PerformanceTracker.displayOperationTime(timeStart, "визначення найменшого й найбільшого ключа в LinkedHashMap");

        System.out.println("Найменший ключ: " + minKey + ", найбільший ключ: " + maxKey);
    }

    void addEntryToLinkedHashMap() {
        long timeStart = System.nanoTime();

        linkedHashMap.put(KEY_TO_ADD, VALUE_TO_ADD);
        linkedHashMapSorted = false;

        PerformanceTracker.displayOperationTime(timeStart, "додавання запису до LinkedHashMap");

        System.out.println("Додано новий запис: соняшник='" + KEY_TO_ADD + "', фермерське господарство='" + VALUE_TO_ADD + "'");
    }

    void removeByKeyFromLinkedHashMap() {
        long timeStart = System.nanoTime();

        String removedValue = linkedHashMap.remove(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "видалення за ключем з LinkedHashMap");

        if (removedValue != null) {
            System.out.println("Видалено запис з ключем '" + KEY_TO_SEARCH_AND_DELETE + "'. Фермерське господарство було: " + removedValue);
        } else {
            System.out.println("Ключ '" + KEY_TO_SEARCH_AND_DELETE + "' не знайдено для видалення.");
        }
    }

    void removeByValueFromLinkedHashMap() {
        long timeStart = System.nanoTime();

        List<Sunflower> keysToRemove = new ArrayList<>();
        for (Map.Entry<Sunflower, String> entry : linkedHashMap.entrySet()) {
            if (VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue())) {
                keysToRemove.add(entry.getKey());
            }
        }

        for (Sunflower key : keysToRemove) {
            linkedHashMap.remove(key);
        }

        PerformanceTracker.displayOperationTime(timeStart, "видалення за значенням з LinkedHashMap");

        System.out.println("Видалено " + keysToRemove.size() + " записів з фермерським господарством '" + VALUE_TO_SEARCH_AND_DELETE + "'");
    }

    /**
     * Головний метод для запуску програми.
     */
    public static void main(String[] args) {
        Map<Sunflower, String> sunflowers = Map.of(
            new Sunflower("Ясон", 180), "Колос",
            new Sunflower("Запорізький 28", 165), "Нива",
            new Sunflower("Дракон", 190), "Обрій",
            new Sunflower("Ясон", 172), "Світанок",
            new Sunflower("Сонячний", 155), "Колос",
            new Sunflower("Богатир", 210), "Злагода",
            new Sunflower("Дракон", 185), "Добробут",
            new Sunflower("Політ", 160), "Родючість",
            new Sunflower("Запорізький 28", 170), "Лан",
            new Sunflower("Оріон", 175), "Хлібороб"
        );

        HashMap<Sunflower, String> hashMap = new HashMap<>(sunflowers);
        LinkedHashMap<Sunflower, String> linkedHashMap = new LinkedHashMap<>(sunflowers);

        BasicDataOperationsUsingMap operations = new BasicDataOperationsUsingMap(hashMap, linkedHashMap);
        operations.executeDataOperations();
    }
}
