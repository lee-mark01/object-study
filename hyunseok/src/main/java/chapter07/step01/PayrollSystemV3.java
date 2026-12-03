package chapter07.step01;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/**
 * V1 - 급여 관리 시스템
 * V2 - 요구사항 추가 - 모든 직원들의 기본급의 총합을 구하자.
 * V3 - 요구사항 추가로 인한 메인 함수 수정
 */
public class PayrollSystemV3 {

    private static final Scanner sc = new Scanner(System.in);
    private static final String[] employees = {"직원A", "직원B", "직원C"};
    private static final Long[] basePays = {400L, 300L, 250L};

    public static void main(String args[]) {
        System.out.println("==== 급여 관리 시스템 ====");
        System.out.println("1. 직원 급여 계산");
        System.out.println("2. 직원 전체 기본급 합계");
        System.out.print("작업을 선택하세요: ");

        String opteration = sc.nextLine();

        switch (opteration) {
            case "1" -> {
                System.out.print("직원 이름을 입력하세요: ");
                String name = sc.nextLine();
                calculatePay(name);
            }

            case "2" -> {
                Long total = sumOfBasePays();
                System.out.println("전체 기본급 합계: " + total);
            }

            default -> System.out.println("잘못된 작업입니다.");
        }
    }

    // 직원 한 명의 급여 계산
    private static void calculatePay(String name) {
        BigDecimal taxRate = getTaxRate();
        Long pay = calculatePayFor(name, taxRate);
        describeResult(name, pay);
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

    // 모든 직원의 기본급 합계 반환
    private static void describeResult(String name, Long pay) {
        System.out.println("이름: " + name + ", 급여: " + pay);
    }


    private static Long sumOfBasePays() {
        Long total = 0L;
        for (Long basePay : basePays) {
            total += basePay;
        }
        return total;
    }
}
