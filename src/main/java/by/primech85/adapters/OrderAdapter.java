package by.primech85.adapters;

import by.primech85.entity.Order;
import by.primech85.fileIO.OrderReader;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class OrderAdapter implements OrderSource {
    private final OrderReader reader = new OrderReader();
    private String path;
    private String separated;

    public OrderAdapter(String path, String separated) {
        this.path = path;
        this.separated = separated;
    }

    @Override
    public List<Order> read() {
        List<Order> orders = new ArrayList<>();
        List<String> subOrders = reader.readLines(path);
        for (String line : subOrders) {
            String[] parts = line.split(Pattern.quote(separated));
            LocalDateTime time = LocalDateTime.parse(parts[0]);
            String name = parts[1];
            BigDecimal total = BigDecimal.valueOf(Long.parseLong(parts[2]));
            orders.add(new Order(time, name, total));
        }
        return orders;
    }
}
