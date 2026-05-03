## Assumptions
- CSV has a header and exactly 5 columns in this order: Id,firstName,lastName,salary,managerId.
- Values do not contain embedded commas or quoted CSV escapes.
- Exactly one CEO exists (managerId is empty).
- Every non-empty managerId references an existing employee.
- Employee IDs are unique.
- managerId empty means no manager.
- "Managers between employee and CEO" excludes the employee and excludes the CEO.
    - Direct report to CEO has 0 managers between.
- Managers with no direct reports are ignored for salary-rule checks.

## PROJECT
- use only Java SE (any version), and Junit (any version) for tests.
- use maven for project structure and build