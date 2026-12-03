package chapter07.step02;

import chapter07.step02.Employees;

import java.math.BigDecimal;
import java.util.Scanner;

public class PayrollSystemV5 {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==== 급여 관리 시스템 ====");
        System.out.println("1. 직원 급여 계산");
        System.out.println("2. 정규 직원 전체 기본급 합계");
        System.out.print("작업을 선택하세요: ");

        String operation = sc.nextLine();

        try {
            switch (operation) {
                case "1" -> {
                    System.out.print("직원 이름을 입력하세요: ");
                    String name = sc.nextLine();

                    BigDecimal taxRate = getTaxRate();
                    BigDecimal pay = Employees.calculatePay(name, taxRate);

                    System.out.println(describeResult(name, pay));
                }
                case "2" -> {
                    BigDecimal total = Employees.sumOfBasePays();
                    System.out.println("전체 기본급 합계: " + total);
                }
                default -> System.out.println("잘못된 작업입니다.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static BigDecimal getTaxRate() {
        System.out.print("세율을 입력하세요: ");
        return new BigDecimal(sc.nextLine());
    }

    private static String describeResult(String name, BigDecimal pay) {
        return "이름: " + name + ", 급여: " + pay;
    }
}