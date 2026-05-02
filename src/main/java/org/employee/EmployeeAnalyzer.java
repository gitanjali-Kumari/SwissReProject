package org.employee;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class EmployeeAnalyzer {
    private static final double MIN_MANAGER_RATIO = 1.20;
    private static final double MAX_MANAGER_RATIO = 1.50;
    private static final int MAX_MANAGERS_BETWEEN_EMPLOYEE_AND_CEO = 4;

    public final Map<Employee, Double> underpaidManagers = new LinkedHashMap<>();
    public final Map<Employee, Double> overpaidManagers = new LinkedHashMap<>();
    public final Map<Employee, Integer> reportingLineViolations = new LinkedHashMap<>();

    public void analyze(List<Employee> employees) {
        underpaidManagers.clear();
        overpaidManagers.clear();
        reportingLineViolations.clear();

        Map<Integer, Employee> byId = new HashMap<>();
        Map<Integer, List<Employee>> directReports = new HashMap<>();
        int ceoCount = 0;

        for (Employee employee : employees) {
            byId.put(employee.getId(), employee);
            if (employee.getManagerId() == null) {
                ceoCount++;
            } else {
                directReports.computeIfAbsent(employee.getManagerId(), ignored -> new ArrayList<>()).add(employee);
            }
        }

        if (ceoCount != 1) {
            throw new IllegalArgumentException("Expected exactly one CEO, found: " + ceoCount);
        }

        for (Map.Entry<Integer, List<Employee>> entry : directReports.entrySet()) {
            Employee manager = byId.get(entry.getKey());
            if (manager == null) {
                continue;
            }

            List<Employee> reports = entry.getValue();
            double totalSalary = 0.0;
            for (Employee report : reports) {
                totalSalary += report.getSalary();
            }
            double avgSalary = totalSalary / reports.size();
            double minAllowed = avgSalary * MIN_MANAGER_RATIO;
            double maxAllowed = avgSalary * MAX_MANAGER_RATIO;

            if (manager.getSalary() < minAllowed) {
                underpaidManagers.put(manager, minAllowed - manager.getSalary());
            } else if (manager.getSalary() > maxAllowed) {
                overpaidManagers.put(manager, manager.getSalary() - maxAllowed);
            }
        }

        for (Employee employee : employees) {
            int managersBetween = countManagersBetweenEmployeeAndCeo(employee, byId);
            if (managersBetween > MAX_MANAGERS_BETWEEN_EMPLOYEE_AND_CEO) {
                reportingLineViolations.put(employee, managersBetween - MAX_MANAGERS_BETWEEN_EMPLOYEE_AND_CEO);
            }
        }
    }

    private int countManagersBetweenEmployeeAndCeo(Employee employee, Map<Integer, Employee> byId) {
        int count = 0;
        Employee current = employee;

        while (current.getManagerId() != null) {
            Employee manager = byId.get(current.getManagerId());
            if (manager == null || manager.getManagerId() == null) {
                break;
            }
            count++;
            current = manager;
        }

        return count;
    }
}
