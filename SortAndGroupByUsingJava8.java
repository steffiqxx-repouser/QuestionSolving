import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.Comparator;

public class SortAndGroupByUsingJava8 {

    public static void main(String[] args) {
        List<EmployeeDetails> employees = Arrays.asList(
                new EmployeeDetails(1, "Alice", 30, "Engineering", 95000),
                new EmployeeDetails(2, "Bob", 28, "Human Resources", 62000),
                new EmployeeDetails(3, "Charlie", 35, "Engineering", 110000),
                new EmployeeDetails(4, "Diana", 32, "Finance", 88000),
                new EmployeeDetails(5, "Ethan", 27, "Human Resources", 58000),
                new EmployeeDetails(6, "Fatima", 41, "Finance", 92000)
        );

        Map<String, List<EmployeeDetails>> employeesByDepartment = employees.stream()
                .collect(Collectors.groupingBy(
                        EmployeeDetails::getDepartmentName,
                        LinkedHashMap::new,
                        Collectors.toList()));

        Comparator<EmployeeDetails> bySalary = Comparator.comparingDouble(EmployeeDetails::getSalary);

        employeesByDepartment.forEach((department, departmentEmployees) -> {
            Optional<EmployeeDetails> highestPaid = departmentEmployees.stream().max(bySalary);
            Optional<EmployeeDetails> lowestPaid = departmentEmployees.stream().min(bySalary);

            System.out.println(department + ":");
            highestPaid.ifPresent(employee -> System.out.println(
                    "  Highest paid: " + employee.getName() + " ($" + employee.getSalary() + ")"));
            lowestPaid.ifPresent(employee -> System.out.println(
                    "  Lowest paid: " + employee.getName() + " ($" + employee.getSalary() + ")"));
        });
    }
}
