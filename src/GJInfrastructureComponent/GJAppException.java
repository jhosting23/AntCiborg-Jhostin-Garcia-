package GJInfrastructureComponent;

import GJInfrastructureComponent.GJTools.GJCMDColor;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GJAppException extends Exception {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
 
    public GJAppException(String message) {
        super(message);
        saveLogFile(null, null, message);
    }
    public GJAppException(Exception e, Class<?> clase, String metodo) {
        super(e.getMessage());
        saveLogFile(e.getMessage(), clase, metodo);
    }
    private void saveLogFile(String error, Class<?> clase, String metodo) {
        String timestamp  = LocalDateTime.now().format(FORMATTER);
        String className  = (clase == null) ? "undefined" : clase.getSimpleName();
        String methodName = (metodo == null || metodo.isBlank()) ? "undefined" : metodo;
        String logMessage = String.format("[ PatException | %s.%s | %s ]  ❱ %s", className, methodName, timestamp, error);

        try (PrintWriter writer = new PrintWriter(new FileWriter(GJAppConfig.LOGFILE, true))) {
            System.err.println(GJCMDColor.BLUE  + logMessage);
            writer.println(logMessage);
        } catch (Exception e) {
            System.err.println(GJCMDColor.RED  + "[AppException.saveLogFile] ❱ " + e.getMessage());
        }finally {
            System.out.println(GJCMDColor.RESET);
        }
    }
}