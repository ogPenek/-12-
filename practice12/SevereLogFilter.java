import java.io.*;
import java.util.Scanner;

public class SevereLogFilter implements LogFilter {

    @Override
    public void filter(String sourceFile, String targetFile, LogLevel level) {
        try (
            FileReader fr = new FileReader(sourceFile);
            BufferedReader br = new BufferedReader(fr);
            Scanner scanner = new Scanner(br);

            FileWriter fw = new FileWriter(targetFile);
            BufferedWriter bw = new BufferedWriter(fw);
            PrintWriter pw = new PrintWriter(bw)
        ) {
            String marker = level.getMarker();
            long processedLines = 0;
            long matchedLines = 0;

            System.out.println("Фільтрація розпочата для рівня: " + level);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                processedLines++;

                if (line.contains(marker)) {
                    pw.println(line); 
                    matchedLines++;
                }
            }

            System.out.println("Фільтрація завершена успішно!");
            System.out.println("Оброблено рядків: " + processedLines);
            System.out.println("Знайдено та записано: " + matchedLines);

        } catch (FileNotFoundException e) {
            System.err.println("Помилка: Файл не знайдено! " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Помилка введення-виведення при роботі з файлами: " + e.getMessage());
        }
    }
}