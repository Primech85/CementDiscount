package by.primech85;

import by.primech85.adapters.OrderAdapter;
import by.primech85.adapters.OrderSource;
import by.primech85.entity.PromotionSettings;
import by.primech85.service.PromotionService;
import by.primech85.validator.InputValidator;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.Map;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            InputValidator validator = new InputValidator(scanner);

            int format = validator.readFileFormat();

            String separator = switch (format) {
                case 1 -> "#";
                case 2 -> "|";
                default -> throw new IllegalStateException();
            };

            Path path = validator.readFilePath();

            BigDecimal price = validator.readPrice();
            BigDecimal startDiscount = validator.readStartDiscount();
            BigDecimal stepDiscount = validator.readStepDiscount();

            PromotionSettings settings = new PromotionSettings(startDiscount, price, stepDiscount);
            OrderSource source = new OrderAdapter(path.toString(), separator);
            PromotionService service = new PromotionService(settings, source);

            Map<String, BigDecimal> companyBill =
                    service.calculatePromotion();

            System.out.println("\nРезультаты расчёта:");

            companyBill.forEach((company, total) ->
                    System.out.println(company + ": " + total)
            );
        }
    }
}
