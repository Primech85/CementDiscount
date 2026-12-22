package by.primech85.validator;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class InputValidator {
    private final Scanner scanner;

    public InputValidator(Scanner scanner) {
        this.scanner = scanner;
    }

    public int readFileFormat() {

        while (true) {
            System.out.println("Выберите формат файла:");
            System.out.println("1. CSV");
            System.out.println("2. TXT");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    return 1;
                case "2":
                    return 2;
                default:
                    System.out.println("Ошибка! Введите 1 или 2.");
            }
        }
    }

    public Path readFilePath() {

        while (true) {
            System.out.print("Введите название файла: ");
            String fileName = scanner.nextLine().trim();
            Path path = Path.of("files", fileName);
            if (Files.isRegularFile(path) && Files.isReadable(path)) {
                return path;
            }
            System.out.println("Файл не найден или недоступен для чтения.");
        }
    }

    public BigDecimal readPrice() {

        while (true) {
            System.out.print("Введите цену цемента за 1 кг: ");
            BigDecimal price = readDecimal();
            if (price != null && price.compareTo(BigDecimal.ONE) >= 0) {
                return price;
            }

            System.out.println("Цена должна быть не меньше 1.");
        }
    }

    public BigDecimal readStartDiscount() {

        while (true) {
            System.out.print("Введите начальную скидку (%): ");
            BigDecimal discount = readDecimal();
            if (discount != null
                    && discount.compareTo(BigDecimal.ZERO) >= 0
                    && discount.compareTo(BigDecimal.valueOf(100)) <= 0) {

                return discount.divide(BigDecimal.valueOf(100));
            }
            System.out.println("Скидка должна быть от 0 до 100%.");
        }
    }

    public BigDecimal readStepDiscount() {
        while (true) {
            System.out.print("Введите шаг скидки (%): ");
            BigDecimal step = readDecimal();
            if (step != null
                    && step.compareTo(BigDecimal.ZERO) > 0
                    && step.compareTo(BigDecimal.valueOf(100)) <= 0) {

                return step.divide(BigDecimal.valueOf(100));
            }
            System.out.println("Шаг должен быть больше 0 и не больше 100%.");
        }
    }

    private BigDecimal readDecimal() {
        String input = scanner.nextLine().trim().replace(',', '.');
        try {
            return new BigDecimal(input);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
