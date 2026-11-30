package chapter07.step04;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SalariedEmployee extends Employee{

    public SalariedEmployee(String name, BigDecimal basePay) {
        super(name, basePay);
    }

    @Override
    public BigDecimal calculatePay(BigDecimal taxRate) {
        return getBasePay()
                .multiply(BigDecimal.ONE.subtract(taxRate))
                .setScale(0, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal monthlyBasePay() {
        return getBasePay();
    }
}
