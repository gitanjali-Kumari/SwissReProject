# Employee Structure Analyzer

## Build and test
- `mvn test`
- `mvn package`

## Run
- `java -cp target/EmployeeProject-1.0-SNAPSHOT.jar org.employee.Main`
- `java -cp target/EmployeeProject-1.0-SNAPSHOT.jar org.employee.Main <path-to-csv>`

If no argument is provided, the app reads `src/main/resources/employees.csv` from the classpath.

## Assumptions
- CSV has a header and exactly 5 columns in this order: `Id,firstName,lastName,salary,managerId`.
- Values do not contain embedded commas or quoted CSV escapes.
- Exactly one CEO exists (`managerId` is empty).
- Every non-empty `managerId` references an existing employee.
- Employee IDs are unique.
- `managerId` empty means no manager.
- "Managers between employee and CEO" excludes the employee and excludes the CEO.
  - Direct report to CEO has `0` managers between.
- Managers with no direct reports are ignored for salary-rule checks.
