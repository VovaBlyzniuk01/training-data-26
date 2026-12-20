import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Клас BasicDataOperationsUsingQueue реалізує роботу з колекціями типу PriorityQueue для Instant.
 */
public class BasicDataOperationsUsingQueue {
    private Instant valueToSearch;
    private Queue<Instant> valueQueue;

    /**
     * Конструктор, який ініціалізує об'єкт з готовими даними.
     *
     * @param valueToSearch Значення для пошуку
     * @param valueArray Масив Instant
     */
    BasicDataOperationsUsingQueue(Instant valueToSearch, Instant[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.valueQueue = new PriorityQueue<>(Arrays.asList(valueArray));
    }

    /**
     * Запускає комплексну обробку даних з використанням черги.
     */
    public void runDataProcessing() {
        findInQueue();
        locateMinMaxInQueue();

        // зберігаємо до файлу відсортовані значення з PriorityQueue (з повторами)
        Instant[] sortedQueueValues = valueQueue.toArray(new Instant[0]);
        Arrays.sort(sortedQueueValues);
        DataFileHandler.writeArrayToFile(sortedQueueValues, BasicDataOperations.SORTED_FILE_PREFIX + ".queue.data");

        performQueueOperations();
    }

    /**
     * Здійснює пошук конкретного значення в черзі Instant.
     */
    private void findInQueue() {
        String operationName = "пошук елемента '" + valueToSearch + "' в PriorityQueue<Instant>";
        long timeStart = System.nanoTime();

        boolean elementExists = this.valueQueue.contains(valueToSearch);

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (elementExists) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в Queue");
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в Queue.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в черзі Instant.
     */
    private void locateMinMaxInQueue() {
        if (valueQueue == null || valueQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }

        long timeStart = System.nanoTime();

        Instant minValue = Collections.min(valueQueue);
        Instant maxValue = Collections.max(valueQueue);

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмального i максимального значення в PriorityQueue<Instant>");

        System.out.println("Найменше значення в Queue: " + minValue);
        System.out.println("Найбільше значення в Queue: " + maxValue);
    }

    /**
     * Виконує операції peek і poll з чергою Instant.
     */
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
