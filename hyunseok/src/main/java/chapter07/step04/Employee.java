package chapter07.step04;

import java.math.BigDecimal;

abstract class Employee {
    private String name;
    private BigDecimal basePay;

    public Employee(String name, BigDecimal basePay) {
        this.name = name;
        this.basePay = basePay;
    }

    abstract BigDecimal calculatePay(BigDecimal taxRate);
    abstract BigDecimal monthlyBasePay();

    public BigDecimal getBasePay() {
        return basePay;
    }

    public String getName() {
        return name;
    }
}
