package by.primech85.adapters;

import by.primech85.entity.Order;
import by.primech85.fileIO.OrderReader;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderAdapter implements OrderSource {
    private final OrderReader reader = new OrderReader();
    private String separated;

    public OrderAdapter(String separated) {
        this.separated = separated;
    }

    @Override
    public List<Order> read(String path) {
        List<Order> orders = new ArrayList<>();
        List<String> subOrders = reader.readLines(path);
        for (String line : subOrders) {
            String[] parts = line.split(separated);
            LocalDateTime time = LocalDateTime.parse(parts[0]);
            String name = parts[1];
            Long total = Long.parseLong(parts[2]);
            orders.add(new Order(time, name, total));
        }
        return orders;
    }
}
