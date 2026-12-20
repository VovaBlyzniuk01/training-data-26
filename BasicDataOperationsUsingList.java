import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Клас BasicDataOperationsUsingList реалізує операції з LinkedList та масивом Instant за допомогою Stream API.
 */
public class BasicDataOperationsUsingList {
    private boolean listSorted = false;
    private boolean arraySorted = false;
    private Instant valueToSearch;
    private Instant[] valueArray;
    private List<Instant> valueList;

    BasicDataOperationsUsingList(Instant valueToSearch, Instant[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.valueArray = valueArray.clone();
        this.valueList = new LinkedList<>(Arrays.asList(valueArray));
    }

    public void executeDataOperations(Instant lower, Instant upper) {
        System.out.println("List: до сортування");
        analyzeCondition(valueList, listSorted, lower, upper);
        findInList();
        locateMinMaxInList();

        sortList();
        System.out.println("List: після сортування");
        analyzeCondition(valueList, listSorted, lower, upper);

        findInList();
        locateMinMaxInList();

        System.out.println("Масив: до сортування");
        analyzeCondition(valueArray, arraySorted, lower, upper);
        findInArray();
        locateMinMaxInArray();

        performArraySorting();
        System.out.println("Масив: після сортування");
        analyzeCondition(valueArray, arraySorted, lower, upper);

        findInArray();
        locateMinMaxInArray();

        DataFileHandler.writeArrayToFile(valueList.toArray(new Instant[0]), BasicDataOperations.SORTED_FILE_PREFIX + ".list.data");
    }

    void performArraySorting() {
        long timeStart = System.nanoTime();

        valueArray = Arrays.stream(valueArray)
                .sorted()
                .toArray(Instant[]::new);
        arraySorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування масиву Instant[]");
    }

    void findInArray() {
        String operationName = "пошук елемента '" + valueToSearch + "' в масивi Instant[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        int position;
        if (arraySorted) {
            position = Arrays.binarySearch(valueArray, valueToSearch);
        } else {
            position = IntStream.range(0, valueArray.length)
                    .filter(index -> valueArray[index].compareTo(valueToSearch) == 0)
                    .findFirst()
                    .orElse(-1);
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (position >= 0) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в масивi за позицією: " + position);
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в масиві.");
        }
    }

    void locateMinMaxInArray() {
        if (valueArray == null || valueArray.length == 0) {
            System.out.println("Масив є пустим або не ініціалізованим.");
            return;
        }

        String operationName = "визначення мiнiмального i максимального значення в масивi Instant[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        Instant minValue;
        Instant maxValue;

        if (arraySorted) {
            minValue = valueArray[0];
            maxValue = valueArray[valueArray.length - 1];
        } else {
            minValue = Arrays.stream(valueArray)
                    .min(Instant::compareTo)
                    .orElseThrow();
            maxValue = Arrays.stream(valueArray)
                    .max(Instant::compareTo)
                    .orElseThrow();
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        System.out.println("Найменше значення в масивi: " + minValue);
        System.out.println("Найбільше значення в масивi: " + maxValue);
    }

    void findInList() {
        String operationName = "пошук елемента '" + valueToSearch + "' в LinkedList<Instant>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        int position;
        if (listSorted) {
            position = Collections.binarySearch(valueList, valueToSearch);
        } else {
            long elementsBeforeMatch = valueList.stream()
                    .takeWhile(value -> value.compareTo(valueToSearch) != 0)
                    .count();
            position = elementsBeforeMatch < valueList.size() ? (int) elementsBeforeMatch : -1;
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (position >= 0) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в LinkedList за позицією: " + position);
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в LinkedList.");
        }
    }

    void locateMinMaxInList() {
        if (valueList == null || valueList.isEmpty()) {
            System.out.println("Колекція LinkedList є пустою або не ініціалізованою.");
            return;
        }

        String operationName = "визначення мiнiмального i максимального значення в LinkedList<Instant>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        Instant minValue;
        Instant maxValue;

        if (listSorted) {
            minValue = valueList.get(0);
            maxValue = valueList.get(valueList.size() - 1);
        } else {
            minValue = valueList.stream()
                    .min(Instant::compareTo)
                    .orElseThrow();
            maxValue = valueList.stream()
                    .max(Instant::compareTo)
                    .orElseThrow();
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        System.out.println("Найменше значення в List: " + minValue);
        System.out.println("Найбільше значення в List: " + maxValue);
    }

    void sortList() {
        long timeStart = System.nanoTime();

        valueList = valueList.stream()
                .sorted()
                .collect(Collectors.toCollection(LinkedList::new));
        listSorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування LinkedList<Instant>");
    }

    public int analyzeCondition(Instant[] values, boolean sorted, Instant lower, Instant upper) {
        if (lower.isAfter(upper)) throw new IllegalArgumentException("Нижня межа перевищує верхню");
        String conditionDescription = "значення в інтервалі [" + lower + "; " + upper + "] включно";
        String phase = sorted ? "після сортування" : "до сортування";
        System.out.println("Масив: вибірка даних " + phase + ". Умова: " + conditionDescription);
        String operationName = "вибірка даних: масив Instant[], " + phase + ", умова: " + conditionDescription;
        long timeStart = System.nanoTime();
        Instant[] matches;
        if (!sorted) {
            matches = Arrays.stream(values)
                    .filter(value -> value.compareTo(lower) >= 0 && value.compareTo(upper) <= 0)
                    .toArray(Instant[]::new);
        } else {
            matches = Arrays.stream(values)
                    .dropWhile(value -> value.compareTo(lower) < 0)
                    .takeWhile(value -> value.compareTo(upper) <= 0)
                    .toArray(Instant[]::new);
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        Arrays.stream(matches).forEach(System.out::println);
        int count = matches.length;
        System.out.println("У масиві знайдено " + count + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return count;
    }

    public int analyzeCondition(List<Instant> values, boolean sorted, Instant lower, Instant upper) {
        if (lower.isAfter(upper)) throw new IllegalArgumentException("Нижня межа перевищує верхню");
        String conditionDescription = "значення в інтервалі [" + lower + "; " + upper + "] включно";
        String phase = sorted ? "після сортування" : "до сортування";
        System.out.println("List: вибірка даних " + phase + ". Умова: " + conditionDescription);
        String operationName = "вибірка даних: LinkedList<Instant>, " + phase + ", умова: " + conditionDescription;
        long timeStart = System.nanoTime();
        List<Instant> matches;
        if (!sorted) {
            matches = values.stream()
                    .filter(value -> value.compareTo(lower) >= 0 && value.compareTo(upper) <= 0)
                    .toList();
        } else {
            matches = values.stream()
                    .dropWhile(value -> value.compareTo(lower) < 0)
                    .takeWhile(value -> value.compareTo(upper) <= 0)
                    .toList();
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        matches.forEach(System.out::println);
        int count = matches.size();
        System.out.println("У List знайдено " + count + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return count;
    }
}
