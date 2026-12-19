package ru.edu.pr11;

import java.util.function.Supplier;

public class SelfCheck {

    private static int failed = 0;
    private static final BonusCalculator CALC = new BonusCalculator();

    public static void main(String[] args) {
        boolean ok = false;
        try {
            run();
            ok = failed == 0;
        } catch (Exception e) {
            System.out.println("FAIL exception " + e.getMessage());
        }
        System.out.println(ok ? "PASS" : "FAIL  complete TODO methods");
        if (!ok) {
            System.exit(1);
        }
    }

    private static void run() {
        check("типовое значение", () -> near(CALC.calculate(new EmployeePerformance(100000, 50, 4, 2)), 15000));
        check("KPI 39.99 — низкая ставка", () -> near(CALC.calculate(new EmployeePerformance(100000, 39.99, 4, 2)), 5000));
        check("KPI 40.00 — высокая ставка", () -> near(CALC.calculate(new EmployeePerformance(100000, 40.00, 4, 2)), 15000));
        check("рейтинг 5 и стаж 6", () -> near(CALC.calculate(new EmployeePerformance(100000, 100, 5, 6)), 22000));
        check("стаж ровно 5 без надбавки", () -> near(CALC.calculate(new EmployeePerformance(100000, 50, 4, 5)), 15000));
        check("оклад 0 даёт 0", () -> near(CALC.calculate(new EmployeePerformance(0, 50, 4, 2)), 0));
        check("отрицательный оклад отклонён", () -> rejects(new EmployeePerformance(-1, 50, 4, 2)));
        check("отрицательный KPI отклонён", () -> rejects(new EmployeePerformance(100000, -1, 4, 2)));
        check("отрицательный рейтинг отклонён", () -> rejects(new EmployeePerformance(100000, 50, -1, 2)));
        check("отрицательный стаж отклонён", () -> rejects(new EmployeePerformance(100000, 50, 4, -1)));
    }

    private static boolean near(double actual, double expected) {
        return Math.abs(actual - expected) < 1e-6;
    }

    private static boolean rejects(EmployeePerformance p) {
        try {
            CALC.calculate(p);
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    private static void check(String name, Supplier<Boolean> test) {
        boolean res;
        try {
            res = test.get();
        } catch (RuntimeException e) {
            res = false;
        }
        System.out.println((res ? "ok   " : "FAIL ") + name);
        if (!res) {
            failed++;
        }
    }
}
