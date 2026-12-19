package ru.edu.pr11;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class BonusCsvRunner {

    private final BonusCalculator calculator;

    public BonusCsvRunner(BonusCalculator calculator) {
        this.calculator = calculator;
    }

    public List<String> process(List<String> lines) {
        List<String> report = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            if (lines.get(i).isBlank()) {
                continue;
            }
            String prefix = "line " + (i + 1) + ": ";
            try {
                report.add(prefix + "bonus " + calculator.calculate(parse(lines.get(i))));
            } catch (IllegalArgumentException e) {
                report.add(prefix + "ERROR " + e.getMessage());
            }
        }
        return report;
    }

    private EmployeePerformance parse(String line) {
        String[] p = line.split(";", -1);
        if (p.length != 4) {
            throw new IllegalArgumentException("ожидается формат salary;kpi;rating;years");
        }
        for (String part : p) {
            if (part.isBlank()) {
                throw new IllegalArgumentException("пустое значение в строке");
            }
        }
        try {
            return new EmployeePerformance(Double.parseDouble(p[0].trim()), Double.parseDouble(p[1].trim()),
                    Integer.parseInt(p[2].trim()), Integer.parseInt(p[3].trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("неверный числовой формат");
        }
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of(args.length > 0 ? args[0] : "data/sample.csv");
        new BonusCsvRunner(new BonusCalculator()).process(Files.readAllLines(file)).forEach(System.out::println);
    }
}
