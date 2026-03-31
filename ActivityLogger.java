import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ActivityLogger {

    private static final String FILE_NAME = "logs.txt";

    public static void log(String action, String details) {

        try {
            File file = new File(FILE_NAME);

            // ✅ Force create file if not exists
            if (!file.exists()) {
                file.createNewFile();
            }

            FileWriter fw = new FileWriter(file, true);

            String logEntry = LocalDateTime.now() + " | " + action + " | " + details + "\n";
            fw.write(logEntry);

            fw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}