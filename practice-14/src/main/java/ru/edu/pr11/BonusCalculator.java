package ru.edu.pr11;

public class BonusCalculator {

    public static final double KPI_THRESHOLD = 40.0;
    public static final double LOW_RATE = 0.05;
    public static final double HIGH_RATE = 0.15;
    public static final double TOP_RATING_BONUS = 0.05;
    public static final double LONG_SERVICE_BONUS = 0.02;
    public static final int TOP_RATING = 5;
    public static final int LONG_SERVICE_YEARS = 5;

    public double calculate(EmployeePerformance p) {
        validate(p);
        double rate = p.kpiPercent() >= KPI_THRESHOLD ? HIGH_RATE : LOW_RATE;
        if (p.rating() == TOP_RATING) {
            rate += TOP_RATING_BONUS;
        }
        if (p.years() > LONG_SERVICE_YEARS) {
            rate += LONG_SERVICE_BONUS;
        }
        return p.salary() * rate;
    }

    private void validate(EmployeePerformance p) {
        if (p == null) {
            throw new IllegalArgumentException("Данные сотрудника не заданы");
        }
        if (p.salary() < 0 || Double.isNaN(p.salary())) {
            throw new IllegalArgumentException("Оклад не может быть отрицательным");
        }
        if (p.kpiPercent() < 0 || Double.isNaN(p.kpiPercent())) {
            throw new IllegalArgumentException("KPI не может быть отрицательным");
        }
        if (p.rating() < 0) {
            throw new IllegalArgumentException("Рейтинг не может быть отрицательным");
        }
        if (p.years() < 0) {
            throw new IllegalArgumentException("Стаж не может быть отрицательным");
        }
    }
}
