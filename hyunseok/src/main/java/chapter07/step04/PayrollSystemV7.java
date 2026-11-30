package chapter07.step04;

import chapter07.step04.Employee;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class PayrollSystemV7 {

    private static final Scanner sc = new Scanner(System.in);
    private static final List<Employee> employees = List.of(
            new SalariedEmployee("직원A", new BigDecimal("400")),
            new SalariedEmployee("직원B", new BigDecimal("300")),
            new SalariedEmployee("직원C", new BigDecimal("250")),
            new HourlyEmployee("아르바이트D", new BigDecimal("1"), 120L),
            new HourlyEmployee("아르바이트E", new BigDecimal("1"), 120L),
            new HourlyEmployee("아르바이트F", new BigDecimal("1"), 120L)
    );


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

                    try {
                        calculatePay(name);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "2" -> sumOfBasePays();
                default -> System.out.println("잘못된 작업입니다.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void calculatePay(String name) {
        Employee employee = finEmployee(name);
        BigDecimal taxRate = getTaxRate();

        BigDecimal pay = employee.calculatePay(taxRate);
        System.out.println(describeResult(employee, pay));
    }

    private static Employee finEmployee(String name) {
        return employees.stream()
                .filter(employee -> employee.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("직원을 찾을 수 없습니다."));
    }

    private static BigDecimal getTaxRate() {
        System.out.print("세율을 입력하세요: ");
        return new BigDecimal(sc.nextLine());
    }

    private static void sumOfBasePays() {
        BigDecimal total = employees.stream()
                .map(Employee::monthlyBasePay)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("정규 직원 전체 기본급 합계: " + total);
    }

    private static String describeResult(Employee employee, BigDecimal pay) {
        return "이름: " + employee.getName() + ", 급여: " + pay;
    }
}