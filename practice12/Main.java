import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner menuScanner = new Scanner(System.in);

        String defaultInput = "system_input.log";
        String defaultOutput = "filtered_output.log";
        LogGenerator.generateTestData(defaultInput, 20000); 

        System.out.println("\n=== Меню фільтрації системних журналів ===");
        System.out.print("Введіть шлях до вхідного файлу [.log] (або натисніть Enter для '" + defaultInput + "'): ");
        String inputFile = menuScanner.nextLine().trim();
        if (inputFile.isEmpty()) inputFile = defaultInput;

        System.out.print("Введіть шлях до файлу виведення (або натисніть Enter для '" + defaultOutput + "'): ");
        String outputFile = menuScanner.nextLine().trim();
        if (outputFile.isEmpty()) outputFile = defaultOutput;

        System.out.println("\nОберіть рівень логування для фільтрації:");
        LogLevel[] levels = LogLevel.values();
        for (int i = 0; i < levels.length; i++) {
            System.out.printf("%d. %s %s\n", i + 1, levels[i].name(), levels[i].getMarker());
        }
        System.out.print("Ваш вибір: ");
        int choice = menuScanner.nextInt();

        if (choice >= 1 && choice <= levels.length) {
            LogLevel selectedLevel = levels[choice - 1];
            LogFilter filter = new SevereLogFilter();
            
            long startTime = System.currentTimeMillis();
            filter.filter(inputFile, outputFile, selectedLevel);
            long endTime = System.currentTimeMillis();
            
            System.out.println("Час виконання операції: " + (endTime - startTime) + " мс.");
        } else {
            System.out.println("Неправильний вибір рівня.");
        }

        menuScanner.close();
    }
}