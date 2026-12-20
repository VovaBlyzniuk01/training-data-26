import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/**
 * Клас BasicDataOperationsUsingList реалізує операції з колекціями типу LinkedList для даних Instant.
 */
public class BasicDataOperationsUsingList {
    private boolean listSorted = false;
    private boolean arraySorted = false;
    private Instant valueToSearch;
    private Instant[] valueArray;
    private List<Instant> valueList;

    /**
     * Конструктор, який ініціалізує об'єкт з готовими даними.
     *
     * @param valueToSearch Значення для пошуку
     * @param valueArray Масив Instant
     */
    BasicDataOperationsUsingList(Instant valueToSearch, Instant[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.valueArray = valueArray.clone();
        this.valueList = new LinkedList<>(Arrays.asList(valueArray));
    }

    /**
     * Виконує комплексні операції з структурами даних.
     */
    public void executeDataOperations(Instant lower, Instant upper) {
        // спочатку працюємо з колекцією List
        System.out.println("List: до сортування");
        analyzeCondition(valueList, listSorted, lower, upper);
        findInList();
        locateMinMaxInList();

        sortList();
        System.out.println("List: після сортування");
        analyzeCondition(valueList, listSorted, lower, upper);

        findInList();
        locateMinMaxInList();

        // потім обробляємо масив
        System.out.println("Масив: до сортування");
        analyzeCondition(valueArray, arraySorted, lower, upper);
        findInArray();
        locateMinMaxInArray();

        performArraySorting();
        System.out.println("Масив: після сортування");
        analyzeCondition(valueArray, arraySorted, lower, upper);

        findInArray();
        locateMinMaxInArray();

        // зберігаємо до окремого файлу відсортований вміст LinkedList
        DataFileHandler.writeArrayToFile(valueList.toArray(new Instant[0]), BasicDataOperations.SORTED_FILE_PREFIX + ".list.data");
    }

    /**
     * Упорядковує масив об'єктів Instant за зростанням.
     */
    void performArraySorting() {
        long timeStart = System.nanoTime();

        Arrays.sort(valueArray);
        arraySorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування масиву Instant[]");
    }

    /**
     * Здійснює пошук конкретного значення в масиві Instant.
     */
    void findInArray() {
        String operationName = "пошук елемента '" + valueToSearch + "' в масивi Instant[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        int position = -1;
        if (arraySorted) {
            position = Arrays.binarySearch(valueArray, valueToSearch);
        } else {
            for (int i = 0; i < valueArray.length; i++) {
                if (valueArray[i].compareTo(valueToSearch) == 0) {
                    position = i;
                    break;
                }
            }
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (position >= 0) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в масивi за позицією: " + position);
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в масиві.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в масиві Instant.
     */
    void locateMinMaxInArray() {
        if (valueArray == null || valueArray.length == 0) {
            System.out.println("Масив є пустим або не ініціалізованим.");
            return;
        }

        String operationName = "визначення мiнiмального i максимального значення в масивi Instant[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        Instant minValue = valueArray[0];
        Instant maxValue = valueArray[0];

        if (arraySorted) {
            maxValue = valueArray[valueArray.length - 1];
        } else {
            for (Instant currentValue : valueArray) {
                if (currentValue.compareTo(minValue) < 0) {
                    minValue = currentValue;
                }
                if (currentValue.compareTo(maxValue) > 0) {
                    maxValue = currentValue;
                }
            }
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        System.out.println("Найменше значення в масивi: " + minValue);
        System.out.println("Найбільше значення в масивi: " + maxValue);
    }

    /**
     * Шукає конкретне значення в колекції LinkedList.
     */
    void findInList() {
        String operationName = "пошук елемента '" + valueToSearch + "' в LinkedList<Instant>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        int position = -1;
        if (listSorted) {
            position = Collections.binarySearch(valueList, valueToSearch);
        } else {
            int index = 0;
            for (Instant value : valueList) {
                if (value.compareTo(valueToSearch) == 0) {
                    position = index;
                    break;
                }
                index++;
            }
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (position >= 0) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в LinkedList за позицією: " + position);
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в LinkedList.");
        }
    }

    /**
     * Визначає найменше і найбільше значення в колекції LinkedList.
     */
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
            minValue = Collections.min(valueList);
            maxValue = Collections.max(valueList);
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        System.out.println("Найменше значення в List: " + minValue);
        System.out.println("Найбільше значення в List: " + maxValue);
    }

    /**
     * Упорядковує колекцію LinkedList за зростанням.
     */
    void sortList() {
        long timeStart = System.nanoTime();

        Collections.sort(valueList);
        listSorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування LinkedList<Instant>");
    }

    /** вибірка даних; sorted=true лише для даних, упорядкованих за зростанням. */
    public int analyzeCondition(Instant[] values, boolean sorted, Instant lower, Instant upper) {
        if (lower.isAfter(upper)) throw new IllegalArgumentException("Нижня межа перевищує верхню");
        String conditionDescription = "значення в інтервалі [" + lower + "; " + upper + "] включно";
        String phase = sorted ? "після сортування" : "до сортування";
        System.out.println("Масив: вибірка даних " + phase + ". Умова: " + conditionDescription);
        String operationName = "вибірка даних: масив Instant[], " + phase + ", умова: " + conditionDescription;
        long timeStart = System.nanoTime();
        Instant[] matches;
        int count = 0;
        int inspected = 0;
        boolean usedBinarySearch = false;
        if (sorted) {
            int lowerIndex = Arrays.binarySearch(values, lower);
            int upperIndex = Arrays.binarySearch(values, upper);
            if (lowerIndex >= 0 && upperIndex >= 0) {
                int from = lowerIndex;
                while (from > 0 && values[from - 1].compareTo(lower) == 0) from--;
                int to = upperIndex + 1;
                while (to < values.length && values[to].compareTo(upper) == 0) to++;
                matches = Arrays.copyOfRange(values, from, to);
                count = matches.length;
                usedBinarySearch = true;
            } else {
                Instant[] buffer = new Instant[values.length];
                for (Instant value : values) {
                    inspected++;
                    if (value.compareTo(upper) > 0) break;
                    if (value.compareTo(lower) >= 0) {
                        buffer[count++] = value;
                    }
                }
                matches = Arrays.copyOf(buffer, count);
            }
        } else {
            Instant[] buffer = new Instant[values.length];
            for (Instant value : values) {
                inspected++;
                if (value.compareTo(lower) >= 0 && value.compareTo(upper) <= 0) {
                    buffer[count++] = value;
                }
            }
            matches = Arrays.copyOf(buffer, count);
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        if (usedBinarySearch) {
            System.out.println("Межі вибірки знайдено методом Arrays.binarySearch()");
        } else {
            System.out.println("Переглянуто елементів: " + inspected);
        }
        DataFileHandler.writeArrayToFile(matches,
                BasicDataOperations.SELECTION_FILE_PREFIX + ".array." + (sorted ? "after" : "before") + ".data");
        System.out.println("У масиві знайдено " + count + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return count;
    }

    /** вибірка даних; sorted=true лише для даних, упорядкованих за зростанням. */
    public int analyzeCondition(List<Instant> values, boolean sorted, Instant lower, Instant upper) {
        if (lower.isAfter(upper)) throw new IllegalArgumentException("Нижня межа перевищує верхню");
        String conditionDescription = "значення в інтервалі [" + lower + "; " + upper + "] включно";
        String phase = sorted ? "після сортування" : "до сортування";
        System.out.println("List: вибірка даних " + phase + ". Умова: " + conditionDescription);
        String operationName = "вибірка даних: LinkedList<Instant>, " + phase + ", умова: " + conditionDescription;
        long timeStart = System.nanoTime();
        List<Instant> matches;
        int count = 0;
        int inspected = 0;
        boolean usedBinarySearch = false;
        if (sorted) {
            int lowerIndex = Collections.binarySearch(values, lower);
            int upperIndex = Collections.binarySearch(values, upper);
            if (lowerIndex >= 0 && upperIndex >= 0) {
                int from = lowerIndex;
                while (from > 0 && values.get(from - 1).compareTo(lower) == 0) from--;
                int to = upperIndex + 1;
                while (to < values.size() && values.get(to).compareTo(upper) == 0) to++;
                matches = new ArrayList<>(values.subList(from, to));
                count = matches.size();
                usedBinarySearch = true;
            } else {
                matches = new ArrayList<>();
                ListIterator<Instant> cursor = values.listIterator();
                while (cursor.hasNext()) {
                    Instant value = cursor.next();
                    inspected++;
                    if (value.compareTo(upper) > 0) break;
                    if (value.compareTo(lower) >= 0) {
                        matches.add(value);
                    }
                }
                count = matches.size();
            }
        } else {
            matches = new ArrayList<>();
            for (Instant value : values) {
                inspected++;
                if (value.compareTo(lower) >= 0 && value.compareTo(upper) <= 0) {
                    matches.add(value);
                }
            }
            count = matches.size();
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        if (usedBinarySearch) {
            System.out.println("Межі вибірки знайдено методом Collections.binarySearch()");
        } else {
            System.out.println("Переглянуто елементів: " + inspected);
        }
        DataFileHandler.writeArrayToFile(matches.toArray(new Instant[0]),
                BasicDataOperations.SELECTION_FILE_PREFIX + ".list." + (sorted ? "after" : "before") + ".data");
        System.out.println("У List знайдено " + count + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return count;
    }
}
