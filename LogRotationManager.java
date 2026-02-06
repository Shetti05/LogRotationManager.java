// LogRotationManager.java
import java.io.*;
import java.nio.file.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LogRotationManager {

    private static final long MAX_SIZE = 1024 * 5; // 5 KB

    public static void main(String[] args) {
        String logFile = "application.log";
        rotateIfNeeded(logFile);
    }

    public static void rotateIfNeeded(String fileName) {
        try {
            File file = new File(fileName);

            if (!file.exists()) {
                System.out.println("Log file not found");
                return;
            }

            if (file.length() > MAX_SIZE) {
                String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
                Path backup = Paths.get(fileName + "." + timestamp);

                Files.move(file.toPath(), backup);
                file.createNewFile();

                System.out.println("🔁 Log rotated: " + backup.getFileName());
            } else {
                System.out.println("✅ Log size within limit");
            }

        } catch (IOException e) {
            System.out.println("Error during log rotation: " + e.getMessage());
        }
    }
}
