package org.employee;

import java.net.URL;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        FileReader reader = new FileReader();
        EmployeeAnalyzer analyzer = new EmployeeAnalyzer();

        try {
            Path filePath = resolveInputPath();
            List<Employee> employees = reader.read(filePath);
            analyzer.analyze(employees);
            printResult(analyzer);
        } catch (Exception e) {
            System.err.println("Failed to process file: " + e.getMessage());
        }
    }

    private static Path resolveInputPath() throws Exception {
        URL resource = Main.class.getClassLoader().getResource("employees.csv");
        if (resource == null) {
            throw new IllegalArgumentException("File not found.");
        }
        return Path.of(resource.toURI());
    }

    private static void printResult(EmployeeAnalyzer analyzer) {
        System.out.println("Managers earning less than they should:");
        printManagerViolations(analyzer.underpaidManagers);
        System.out.println();

        System.out.println("Managers earning more than they should:");
        printManagerViolations(analyzer.overpaidManagers);
        System.out.println();

        System.out.println("Employees with too long reporting lines:");
        if (analyzer.reportingLineViolations.isEmpty()) {
            System.out.println("  None");
            return;
        }

        for (Employee employee : analyzer.reportingLineViolations.keySet()) {
            int excessManagers = analyzer.reportingLineViolations.get(employee);
            System.out.printf("  %s %s (id=%d): too long by %d manager(s)%n", employee.getFirstName(), employee.getLastName(), employee.getId(), excessManagers);
        }
    }

    private static void printManagerViolations(java.util.Map<Employee, Double> violations) {
        if (violations.isEmpty()) {
            System.out.println("  None");
            return;
        }

        for (Employee manager : violations.keySet()) {
            double deviation = violations.get(manager);
            System.out.printf("  %s %s (id=%d): deviation %.2f%n", manager.getFirstName(), manager.getLastName(), manager.getId(), deviation);
        }
    }
}
