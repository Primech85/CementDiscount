package by.primech85.entity;

import java.time.LocalDateTime;
import java.util.Objects;

public class Order {
    private LocalDateTime time;
    private String nameCompany;
    private Long totalCement;

    public Order(LocalDateTime time, String nameCompany, Long totalCement) {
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

    public Long getTotalCement() {
        return totalCement;
    }

    public void setTotalCement(Long totalCement) {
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
