import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.Instant;
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Клас DataFileHandler управляє роботою з файлами даних Instant за допомогою Stream API.
 */
public class DataFileHandler {
    /**
     * Завантажує масив об'єктів Instant з файлу.
     *
     * @param filePath Шлях до файлу з даними.
     * @return Масив об'єктів Instant.
     */
    public static Instant[] loadArrayFromFile(String filePath) {
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filePath))) {
            return fileReader.lines()
                    .map(currentLine -> currentLine.trim().replaceAll("^\\uFEFF", ""))
                    .filter(currentLine -> !currentLine.isEmpty())
                    .map(Instant::parse)
                    .toArray(Instant[]::new);
        } catch (IOException ioException) {
            throw new UncheckedIOException("Не вдалося прочитати " + filePath, ioException);
        }
    }

    /**
     * Зберігає масив об'єктів Instant у файл.
     *
     * @param valueArray Масив об'єктів Instant.
     * @param filePath Шлях до файлу для збереження.
     */
    public static void writeArrayToFile(Instant[] valueArray, String filePath) {
        try (BufferedWriter fileWriter = new BufferedWriter(new FileWriter(filePath))) {
            String content = Arrays.stream(valueArray)
                    .map(Instant::toString)
                    .collect(Collectors.joining(System.lineSeparator()));
            fileWriter.write(content);
            if (valueArray.length > 0) {
                fileWriter.newLine();
            }
        } catch (IOException ioException) {
            throw new UncheckedIOException("Не вдалося записати " + filePath, ioException);
        }
    }
}
