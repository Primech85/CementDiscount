package by.primech85.adapters;

import by.primech85.domain.Order;

import java.util.List;

public interface OrderSource {
    List<Order> read();
}
