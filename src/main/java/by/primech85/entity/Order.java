package by.primech85.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Order {
    private LocalDateTime time;
    private String nameCompany;
    private BigDecimal totalCement;

    public Order(LocalDateTime time, String nameCompany, BigDecimal totalCement) {
        this.time = time;
        this.nameCompany = nameCompany;
        this.totalCement = totalCement;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public String getNameCompany() {
        return nameCompany;
    }

    public void setNameCompany(String nameCompany) {
        this.nameCompany = nameCompany;
    }

    public BigDecimal getTotalCement() {
        return totalCement;
    }

    public void setTotalCement(BigDecimal totalCement) {
        this.totalCement = totalCement;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(time, order.time) && Objects.equals(nameCompany, order.nameCompany) && Objects.equals(totalCement, order.totalCement);
    }

    @Override
    public int hashCode() {
        return Objects.hash(time, nameCompany, totalCement);
    }
}
