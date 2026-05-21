import java.io.*;
import java.time.Instant;
import java.util.Random;

public class LogGenerator {
    public static void generateTestData(String filename, int lineCount) {
        LogLevel[] levels = LogLevel.values();
        String[] modules = {"AuthModule", "PaymentService", "DatabasePool", "NetworkUI", "CacheManager"};
        String[] messages = {"User logged in", "Connection timeout", "Query executed in 45ms", "Failed to load resource", "Cache cleared"};
        Random random = new Random();

        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(filename)))) {
            for (int i = 1; i <= lineCount; i++) {
                String timestamp = Instant.now().toString();
                LogLevel level = levels[random.nextInt(levels.length)];
                String module = modules[random.nextInt(modules.length)];
                String message = messages[random.nextInt(messages.length)];
                
                pw.printf("%d %s %s %s: %s\n", i, timestamp, level.getMarker(), module, message);
            }
            System.out.println("Тестовий файл логів '" + filename + "' успішно згенеровано (" + lineCount + " рядків).");
        } catch (IOException e) {
            System.err.println("Не вдалося згенерувати тестові дані: " + e.getMessage());
        }
    }
}