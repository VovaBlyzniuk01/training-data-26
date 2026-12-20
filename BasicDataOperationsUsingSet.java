import java.time.Instant;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Клас BasicDataOperationsUsingSet реалізує операції з множиною HashSet для Instant (Stream API).
 */
public class BasicDataOperationsUsingSet {
    Instant valueToSearch;
    int sourceValueCount;
    Set<Instant> valueSet = new HashSet<>();

    BasicDataOperationsUsingSet(Instant valueToSearch, Instant[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.sourceValueCount = valueArray.length;
        this.valueSet = new HashSet<>(Arrays.asList(valueArray));
    }

    public void executeDataAnalysis() {
        findInSet();
        locateMinMaxInSet();
        analyzeDuplicates();

        Instant[] sortedSetValues = valueSet.stream()
                .sorted()
                .toArray(Instant[]::new);
        DataFileHandler.writeArrayToFile(sortedSetValues, BasicDataOperations.SORTED_FILE_PREFIX + ".set.data");
    }

    private void findInSet() {
        String operationName = "пошук елемента '" + valueToSearch + "' в HashSet<Instant>";
        long timeStart = System.nanoTime();

        boolean elementExists = valueSet.stream()
                .anyMatch(value -> value.equals(valueToSearch));

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (elementExists) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в HashSet");
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в HashSet.");
        }
    }

    private void locateMinMaxInSet() {
        if (valueSet == null || valueSet.isEmpty()) {
            System.out.println("HashSet є пустим або не ініціалізованим.");
            return;
        }

        long timeStart = System.nanoTime();

        Instant minValue = valueSet.stream()
                .min(Instant::compareTo)
                .orElseThrow();
        Instant maxValue = valueSet.stream()
                .max(Instant::compareTo)
                .orElseThrow();

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмального i максимального значення в HashSet<Instant>");

        System.out.println("Найменше значення в HashSet: " + minValue);
        System.out.println("Найбільше значення в HashSet: " + maxValue);
    }

    private void analyzeDuplicates() {
        System.out.println("Кiлькiсть вхiдних значень: " + sourceValueCount);
        System.out.println("Кiлькiсть елементiв в HashSet: " + valueSet.size());
        System.out.println("Повторних входжень, вiдкинутих HashSet: " + (sourceValueCount - valueSet.size()));
    }
}
