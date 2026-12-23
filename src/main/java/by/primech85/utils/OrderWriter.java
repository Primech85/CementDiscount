package by.primech85.utils;

import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class OrderWriter {
    public void write(String path, Map<String, BigDecimal> companyBill) {
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(path))) {
            for (Map.Entry<String, BigDecimal> entry : companyBill.entrySet()) {
                writer.write(entry.getKey() + " - " + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Ошибка записи в файл: " + e.getMessage());
        }
        System.out.println("Данные успешно записались");
    }
}
