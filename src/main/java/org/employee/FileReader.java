package org.employee;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileReader {

    public List<Employee> read(Path csvPath) throws IOException {
        List<Employee> employees = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new java.io.FileReader(csvPath.toFile()))) {
            String line = reader.readLine();

            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                employees.add(parse(line));
            }
        }

        return employees;
    }

    private Employee parse(String line) {
        String[] parts = line.split(",", -1);
        int id = Integer.parseInt(parts[0].trim());
        String firstName = parts[1].trim();
        String lastName = parts[2].trim();
        double salary = Double.parseDouble(parts[3].trim());
        String managerIdValue = parts[4].trim();
        Integer managerId = managerIdValue.isEmpty() ? null : Integer.parseInt(managerIdValue);

        return new Employee(id, firstName, lastName, salary, managerId);
    }
}
