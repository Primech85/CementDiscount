package by.primech85.adapters;

import by.primech85.entity.Order;

import java.util.List;

public interface OrderSource {
    List<Order> read(String path);
}
