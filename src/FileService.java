import java.io.*;
import java.nio.charset.StandardCharsets;

public class FileService {

    public static void saveToFile(File file, String content) {
        if (file == null) {
            throw new IllegalArgumentException("Failas nepasirinktas.");
        }

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
            writer.write(content);
        } catch (IOException e) {
            throw new RuntimeException("Nepavyko išsaugoti failo: " + e.getMessage(), e);
        }
    }

    public static String readFromFile(File file) {
        if (file == null) {
            throw new IllegalArgumentException("Failas nepasirinktas.");
        }

        StringBuilder content = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {

            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (!firstLine) {
                    content.append(System.lineSeparator());
                }
                content.append(line);
                firstLine = false;
            }

            return content.toString();
        } catch (IOException e) {
            throw new RuntimeException("Nepavyko nuskaityti failo: " + e.getMessage(), e);
        }
    }
}