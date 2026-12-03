package chapter07.step01;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/**
 * V1 - 급여 관리 시스템
 * V2 - 요구사항 추가 - 모든 직원들의 기본급의 총합을 구하자.
 * V3 - 요구사항 추가로 인한 메인 함수 수정
 * V4 - 요구사항 추가 - 아르바이트 직원 급여 계산
 */
public class PayrollSystemV4 {

    private static final Scanner sc = new Scanner(System.in);
    private static final String[] employees = {"직원A", "직원B", "직원C", "아르바이트D", "아르바이트E", "아르바이트F"};
    private static final Long[] basePays = {400L, 300L, 250L, 1L, 1L, 2L};
    private static final boolean[] hourlys = {false, false, false, true, true, true}; // 특정 인덱스 값이 true면 아르바이트 직원
    private static final Long[] timeCards = {0L, 0L, 0L, 120L, 120L, 120L}; // 한달 간  업무 누적, 직원은 0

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

    private static BigDecimal getTaxRate() {
        System.out.print("세율을 입력하세요: ");
        return new BigDecimal(sc.nextLine());
    }

    private static Long calculatePayFor(int index, BigDecimal taxRate) {
        BigDecimal basePay = BigDecimal.valueOf(basePays[index]);

        return basePay
                .multiply(BigDecimal.ONE.subtract(taxRate))
                .setScale(0, RoundingMode.HALF_UP)
                .longValueExact();
    }

    // 직원 이름에 해당하는 인덱스를 찾는다.
    private static int findEmployeeIndex(String name) {
        for (int i = 0; i < employees.length; i++) {
            if(name.equals(employees[i])) {
                return i;
            }
        }

        throw new IllegalArgumentException("직원을 찾을 수 없습니다.");
    }

    // 직원 한 명의 급여 계산
    private static void calculatePay(String name) {
        int index = findEmployeeIndex(name);
        BigDecimal taxRate = getTaxRate();
        Long pay = 0L;

        if(hourlys[index]) {
            pay = calculateHourlyPayFor(index, taxRate);
        } else {
            pay = calculatePayFor(index, taxRate);
        }

        describeResult(name, pay);
    }


    private static void describeResult(String name, Long pay) {
        System.out.println("이름: " + name + ", 급여: " + pay);
    }

    // 모든 직원의 기본급 합계 반환
    private static Long sumOfBasePays() {
        Long total = 0L;
        for (int i = 0; i < employees.length; i++) {
            if(!hourlys[i]) {
                total += basePays[i];
            }
        }

        return total;
    }

    // 아르바이트, 직원을 확인한다. true일시 아르바이트
    private static boolean isHourly(String name) {
        int index = findEmployeeIndex(name);
        return hourlys[index];
    }

    // 아르바이트 직원 급여 계산
    private static Long calculateHourlyPayFor(int index, BigDecimal taxRate) {
        BigDecimal hourlyWage = BigDecimal.valueOf(basePays[index]);
        BigDecimal hoursWorked = BigDecimal.valueOf(timeCards[index]);
        BigDecimal basePay = hourlyWage.multiply(hoursWorked);

        return basePay
                .multiply(BigDecimal.ONE.subtract(taxRate))
                .setScale(0, RoundingMode.HALF_UP)
                .longValueExact();
    }

}
