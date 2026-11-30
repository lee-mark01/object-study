package chapter07.step02;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Employees {

    private static final String[] employees = {
            "직원A", "직원B", "직원C",
            "직원D", "직원E", "직원F"
    };

    // 정규 직원은 월급, 아르바이트 직원은 시급
    private static final BigDecimal[] basePays = {
            new BigDecimal("400"),
            new BigDecimal("300"),
            new BigDecimal("250"),
            new BigDecimal("1"),
            new BigDecimal("1"),
            new BigDecimal("1.5")
    };

    // true이면 아르바이트 직원
    private static final boolean[] hourlys = {
            false, false, false,
            true, true, true
    };

    // 아르바이트 직원의 월간 근무 시간
    private static final long[] timeCards = {
            0, 0, 0,
            120, 120, 120
    };

    // 직원 유형에 맞는 급여를 계산한다.
    public static BigDecimal calculatePay(String name, BigDecimal taxRate) {
        int index = findEmployeeIndex(name);

        if (hourlys[index]) {
            return calculateHourlyPayFor(index, taxRate);
        }

        return calculateRegularPayFor(index, taxRate);
    }

    // 정규 직원 급여: 기본급 - (기본급 × 세율)
    private static BigDecimal calculateRegularPayFor(
            int index,
            BigDecimal taxRate
    ) {
        return basePays[index]
                .multiply(BigDecimal.ONE.subtract(taxRate))
                .setScale(0, RoundingMode.HALF_UP);
    }

    // 아르바이트 급여: 시급 × 근무 시간 - (급여 × 세율)
    private static BigDecimal calculateHourlyPayFor(
            int index,
            BigDecimal taxRate
    ) {
        BigDecimal basePay = basePays[index]
                .multiply(BigDecimal.valueOf(timeCards[index]));

        return basePay
                .multiply(BigDecimal.ONE.subtract(taxRate))
                .setScale(0, RoundingMode.HALF_UP);
    }

    // 정규 직원의 기본급 합계만 구한다.
    public static BigDecimal sumOfBasePays() {
        BigDecimal total = BigDecimal.ZERO;

        for (int i = 0; i < employees.length; i++) {
            if (!hourlys[i]) {
                total = total.add(basePays[i]);
            }
        }

        return total;
    }

    // 클래스 내부에서 직원 이름으로 인덱스를 찾는다.
    private static int findEmployeeIndex(String name) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i].equals(name)) {
                return i;
            }
        }

        throw new IllegalArgumentException("직원을 찾을 수 없습니다: " + name);
    }
}