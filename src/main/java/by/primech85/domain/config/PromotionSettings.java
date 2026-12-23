package by.primech85.domain.config;

import java.math.BigDecimal;

public class PromotionSettings {
    private BigDecimal startDiscount;
    private BigDecimal priceCementOneKg;
    private BigDecimal stepDiscount;

    public PromotionSettings(BigDecimal startDiscount, BigDecimal priceCementOneKg, BigDecimal stepDiscount) {
        this.startDiscount = startDiscount;
        this.priceCementOneKg = priceCementOneKg;
        this.stepDiscount = stepDiscount;
    }

    public BigDecimal getStartDiscount() {
        return startDiscount;
    }

    public void setStartDiscount(BigDecimal startDiscount) {
        this.startDiscount = startDiscount;
    }

    public BigDecimal getPriceCementOneKg() {
        return priceCementOneKg;
    }

    public void setPriceCementOneKg(BigDecimal priceCementOneKg) {
        this.priceCementOneKg = priceCementOneKg;
    }

    public BigDecimal getStepDiscount() {
        return stepDiscount;
    }

    public void setStepDiscount(BigDecimal stepDiscount) {
        this.stepDiscount = stepDiscount;
    }
}
