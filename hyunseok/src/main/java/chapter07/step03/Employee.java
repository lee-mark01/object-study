package chapter07.step03;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Employee {
    private final String name;
    private final BigDecimal basePay;
    private final boolean hourly;
    private final long timeCard;

    public Employee(String name, BigDecimal basePay, boolean hourly, long timeCard) {
        this.name = name;
        this.basePay = basePay;
        this.hourly = hourly;
        this.timeCard = timeCard;
    }

    public String getName() {
        return name;
    }

    // 직원 유형에 맞는 세후 급여를 계산한다.
    public BigDecimal calculatePay(BigDecimal taxRate) {
        BigDecimal payBeforeTax;

        if(hourly) {
            payBeforeTax = basePay.multiply(BigDecimal.valueOf(timeCard));
        } else {
            payBeforeTax = basePay;
        }

        return payBeforeTax
                .multiply(BigDecimal.ONE.subtract(taxRate))
                .setScale(0, RoundingMode.HALF_UP);
    }

    // 정규 직원이면 기본금, 아르바이트면 0을 반환한ㄷ.
    public BigDecimal monthlyBasePay() {
        if(hourly) {
            return BigDecimal.ZERO;
        }

        return basePay;
    }
}
