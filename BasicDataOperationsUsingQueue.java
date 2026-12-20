import java.time.Instant;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Клас BasicDataOperationsUsingQueue реалізує роботу з чергою PriorityQueue для Instant (Stream API).
 */
public class BasicDataOperationsUsingQueue {
    private Instant valueToSearch;
    private Queue<Instant> valueQueue;

    BasicDataOperationsUsingQueue(Instant valueToSearch, Instant[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.valueQueue = new PriorityQueue<>(Arrays.asList(valueArray));
    }

    public void runDataProcessing() {
        findInQueue();
        locateMinMaxInQueue();

        Instant[] sortedQueueValues = valueQueue.stream()
                .sorted()
                .toArray(Instant[]::new);
        DataFileHandler.writeArrayToFile(sortedQueueValues, BasicDataOperations.SORTED_FILE_PREFIX + ".queue.data");

        performQueueOperations();
    }

    private void findInQueue() {
        String operationName = "пошук елемента '" + valueToSearch + "' в PriorityQueue<Instant>";
        long timeStart = System.nanoTime();

        boolean elementExists = valueQueue.stream()
                .anyMatch(value -> value.equals(valueToSearch));

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (elementExists) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в Queue");
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в Queue.");
        }
    }

    private void locateMinMaxInQueue() {
        if (valueQueue == null || valueQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }

        long timeStart = System.nanoTime();

        Instant minValue = valueQueue.stream()
                .min(Instant::compareTo)
                .orElseThrow();
        Instant maxValue = valueQueue.stream()
                .max(Instant::compareTo)
                .orElseThrow();

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмального i максимального значення в PriorityQueue<Instant>");

        System.out.println("Найменше значення в Queue: " + minValue);
        System.out.println("Найбільше значення в Queue: " + maxValue);
    }

    private void performQueueOperations() {
        if (valueQueue == null || valueQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }

        Instant headElement = valueQueue.peek();
        System.out.println("Головний елемент черги (peek): " + headElement);

        headElement = valueQueue.poll();
        System.out.println("Видалений елемент черги (poll): " + headElement);

        headElement = valueQueue.peek();
        System.out.println("Новий головний елемент черги: " + headElement);
    }
}
