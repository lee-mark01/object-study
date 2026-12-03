package chapter07.step04;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class HourlyEmployee extends Employee{
    private final Long timeCard;

    public HourlyEmployee(String name, BigDecimal basePay, Long timeCard) {
        super(name, basePay);
        this.timeCard = timeCard;
    }

    @Override
    BigDecimal calculatePay(BigDecimal taxRate) {
        BigDecimal payBeforeTax =
                getBasePay().multiply(BigDecimal.valueOf(timeCard));

        return payBeforeTax
                .multiply(BigDecimal.ONE.subtract(taxRate))
                .setScale(0, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal monthlyBasePay() {
        return BigDecimal.ZERO;
    }
}
