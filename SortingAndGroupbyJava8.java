import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SortingAndGroupbyJava8 {

    public static void main(String[] args) {
        List<EmployeeDetails1> employees = Arrays.asList(
                new EmployeeDetails1(1, "Alice", 30, "Engineering", 95000),
                new EmployeeDetails1(2, "Bob", 28, "Human Resources", 62000),
                new EmployeeDetails1(3, "Charlie", 35, "Engineering", 110000),
                new EmployeeDetails1(4, "Diana", 32, "Finance", 88000),
                new EmployeeDetails1(5, "Ethan", 27, "Human Resources", 58000),
                new EmployeeDetails1(6, "Fatima", 41, "Finance", 92000)
        );

        Map<String, List<EmployeeDetails1>> employeesByDepartment = employees.stream()
                .collect(Collectors.groupingBy(
                        EmployeeDetails1::getDepartmentName,
                        LinkedHashMap::new,
                        Collectors.toList()));

        employeesByDepartment.forEach((department, departmentEmployees) -> {
            int highestAge = departmentEmployees.stream()
                    .mapToInt(EmployeeDetails1::getAge)
                    .max()
                    .getAsInt();
            int lowestAge = departmentEmployees.stream()
                    .mapToInt(EmployeeDetails1::getAge)
                    .min()
                    .getAsInt();

            System.out.println(department + ":");
            departmentEmployees.stream()
                    .filter(employee -> employee.getAge() == highestAge)
                    .forEach(employee -> System.out.println(
                            "  Highest aged: " + employee.getName() + " (" + employee.getAge() + ")"));
            departmentEmployees.stream()
                    .filter(employee -> employee.getAge() == lowestAge)
                    .forEach(employee -> System.out.println(
                            "  Lowest aged: " + employee.getName() + " (" + employee.getAge() + ")"));
        });
    }
}
