package org.employee;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmployeeAnalyzerTest {

    private final EmployeeAnalyzer analyzer = new EmployeeAnalyzer();

    @Test
    void findsUnderpaidAndOverpaidManagers() {
        Employee ceo = new Employee(1, "Ceo", "Boss", 100_000, null);
        Employee underpaidManager = new Employee(2, "Under", "Paid", 50_000, 1);
        Employee overpaidManager = new Employee(3, "Over", "Paid", 100_000, 1);
        Employee dev1 = new Employee(4, "Dev", "One", 50_000, 2);
        Employee dev2 = new Employee(5, "Dev", "Two", 50_000, 2);
        Employee qa1 = new Employee(6, "Qa", "One", 40_000, 3);
        Employee qa2 = new Employee(7, "Qa", "Two", 40_000, 3);

        analyzer.analyze(List.of(
                ceo, underpaidManager, overpaidManager, dev1, dev2, qa1, qa2
        ));

        assertEquals(1, analyzer.underpaidManagers.size());
        assertEquals(10_000.0, analyzer.underpaidManagers.get(underpaidManager), 0.0001);

        assertEquals(1, analyzer.overpaidManagers.size());
        assertEquals(40_000.0, analyzer.overpaidManagers.get(overpaidManager), 0.0001);
    }

    @Test
    void findsEmployeesWithTooLongReportingLine() {
        List<Employee> employees = List.of(
                new Employee(1, "Ceo", "Boss", 120_000, null),
                new Employee(2, "M1", "L1", 90_000, 1),
                new Employee(3, "M2", "L2", 80_000, 2),
                new Employee(4, "M3", "L3", 70_000, 3),
                new Employee(5, "M4", "L4", 60_000, 4),
                new Employee(6, "M5", "L5", 50_000, 5),
                new Employee(7, "IC", "Deep", 40_000, 6)
        );

        analyzer.analyze(employees);

        assertEquals(1, analyzer.reportingLineViolations.size());
        assertEquals(1, analyzer.reportingLineViolations.get(employees.get(6)));
    }

    @Test
    void rejectsMultipleCeos() {
        List<Employee> employees = List.of(
                new Employee(1, "A", "A", 100_000, null),
                new Employee(2, "B", "B", 90_000, null)
        );

        assertThrows(IllegalArgumentException.class, () -> analyzer.analyze(employees));
    }
}
