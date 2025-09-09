import java.io.*;
import java.util.*;

public class ParseIni {
    public static void main(String[] args) {
        Map<String, String> config = new LinkedHashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("db.ini"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // пропускаем пустые строки и комментарии
                if (line.trim().isEmpty() || line.trim().startsWith("#")) continue;

                String[] parts = line.split("=", 2); // только 2 части!
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    String value = parts[1].trim();
                    config.put(key, value);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Вывод результата
        for (Map.Entry<String, String> entry : config.entrySet()) {
            System.out.printf("\"%s\" -> \"%s\"%n", entry.getKey(), entry.getValue());
        }
    }
}
