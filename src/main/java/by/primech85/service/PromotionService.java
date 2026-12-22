package by.primech85.service;

import by.primech85.adapters.OrderSource;
import by.primech85.entity.Order;
import by.primech85.entity.PromotionSettings;
import by.primech85.sort.TimeComparator;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

public class PromotionService {
    private final PromotionSettings promotionSettings;
    private final OrderSource source;
    private final TimeComparator tcomp = new TimeComparator();

    public PromotionService(PromotionSettings promotionSettings, OrderSource source) {
        this.promotionSettings = promotionSettings;
        this.source = source;
    }

    public HashMap<String, BigDecimal> calculatePromotion() {
        List<Order> orders = source.read();
        orders.sort(tcomp);
        HashMap<String, BigDecimal> companyBill = new HashMap<>();
        BigDecimal discount = promotionSettings.getStartDiscount();
        for (Order or : orders) {
            String nameCompany = or.getNameCompany();
            BigDecimal price = or.getTotalCement()
                    .multiply(promotionSettings.getPriceCementOneKg())
                    .multiply(BigDecimal.ONE.subtract(
                            discount));
            discount = discount.subtract(promotionSettings.getStepDiscount())
                    .max(BigDecimal.ZERO);
            if (companyBill.containsKey(nameCompany)) {
                BigDecimal newprice = companyBill.get(nameCompany).add(price);
                companyBill.put(nameCompany, newprice);
            } else {
                companyBill.put(nameCompany, price);
            }
        }
        return companyBill;
    }
}
