package ru.edu.pr11;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class BonusCalculatorTest {

    private static final double DELTA = 1e-6;

    private BonusCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new BonusCalculator();
    }

    @Test
    void typicalValue() {
        EmployeePerformance p = new EmployeePerformance(100000, 50, 4, 2);

        double bonus = calculator.calculate(p);

        assertEquals(15000, bonus, DELTA);
    }

    @Test
    void negativeSalaryMustBeRejected() {
        EmployeePerformance p = new EmployeePerformance(-1, 50, 4, 2);

        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(p));
    }

    @Test
    void negativeKpiMustBeRejected() {
        EmployeePerformance p = new EmployeePerformance(100000, -1, 4, 2);

        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(p));
    }

    @Test
    void negativeRatingMustBeRejected() {
        EmployeePerformance p = new EmployeePerformance(100000, 50, -1, 2);

        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(p));
    }

    @Test
    void negativeYearsMustBeRejected() {
        EmployeePerformance p = new EmployeePerformance(100000, 50, 4, -1);

        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(p));
    }

    @Test
    void missingDataMustBeRejected() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(null));
    }

    @Test
    void boundaryAtKpiThreshold() {
        EmployeePerformance below = new EmployeePerformance(100000, 39.99, 4, 2);
        EmployeePerformance at = new EmployeePerformance(100000, 40.00, 4, 2);

        double lowBonus = calculator.calculate(below);
        double highBonus = calculator.calculate(at);

        assertEquals(5000, lowBonus, DELTA);
        assertEquals(15000, highBonus, DELTA);
    }

    @Test
    void zeroKpiIsAllowed() {
        EmployeePerformance p = new EmployeePerformance(100000, 0, 4, 2);

        double bonus = calculator.calculate(p);

        assertEquals(5000, bonus, DELTA);
    }

    @Test
    void zeroSalaryGivesZeroBonus() {
        EmployeePerformance p = new EmployeePerformance(0, 50, 4, 2);

        double bonus = calculator.calculate(p);

        assertEquals(0, bonus, DELTA);
    }

    @Test
    void topRatingAddsFivePercent() {
        EmployeePerformance top = new EmployeePerformance(100000, 50, 5, 2);
        EmployeePerformance regular = new EmployeePerformance(100000, 50, 4, 2);

        assertEquals(20000, calculator.calculate(top), DELTA);
        assertEquals(15000, calculator.calculate(regular), DELTA);
    }

    @Test
    void boundaryAtFiveYears() {
        EmployeePerformance five = new EmployeePerformance(100000, 50, 4, 5);
        EmployeePerformance six = new EmployeePerformance(100000, 50, 4, 6);

        assertEquals(15000, calculator.calculate(five), DELTA);
        assertEquals(17000, calculator.calculate(six), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "0, 5000",
            "39.99, 5000",
            "40.00, 15000",
            "40.01, 15000",
            "100, 15000"
    })
    void kpiThresholdTable(double kpi, double expected) {
        EmployeePerformance p = new EmployeePerformance(100000, kpi, 4, 2);

        double bonus = calculator.calculate(p);

        assertEquals(expected, bonus, DELTA);
    }
}
