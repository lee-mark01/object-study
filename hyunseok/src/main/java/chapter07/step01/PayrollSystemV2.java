package chapter07.step01;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/**
 * 급여 관리 시스템
 * 요구사항 추가 - 모든 직원들의 기본급의 총합을 구하자.
 */
public class PayrollSystemV2 {

    private static final Scanner sc = new Scanner(System.in);
    private static final String[] employees = {"직원A", "직원B", "직원C"};
    private static final Long[] basePays = {400L, 300L, 250L};

    public static void main(String args[]) {
        System.out.println("==== 급여 관리 시스템 ====");
        System.out.print("직원 이름을 입력하세요: ");

        String name = sc.nextLine();
        try {
            BigDecimal taxRate = getTaxRate();
            Long pay = calculatePayFor(name, taxRate);
            describeResult(name, pay);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static BigDecimal getTaxRate() {
        System.out.print("세율을 입력하세요: ");
        return new BigDecimal(sc.nextLine());
    }

    private static Long calculatePayFor(String name, BigDecimal taxRate) {
        for (int i = 0; i < employees.length; i++) {
            if(name.equals(employees[i])){
                BigDecimal basePay = BigDecimal.valueOf(basePays[i]);

                // 기본급 - (기본급 * 소득세율)
                return basePay
                        .multiply(BigDecimal.ONE.subtract(taxRate))
                        .setScale(0, RoundingMode.HALF_UP)
                        .longValueExact();
            }
        }

        throw new IllegalArgumentException("직원을 찾을 수 없습니다.");
    }

    private static void describeResult(String name, Long pay) {
        System.out.println("이름: " + name + ", 급여: " + pay);
    }

    private static void sumOfBasePays(Long[] basePays) {
        Long total = 0L;
        for (Long basePay : basePays) {
            total += basePay;
        }

        System.out.println(total);
    }
}
