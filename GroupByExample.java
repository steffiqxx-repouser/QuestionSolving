import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByExample {

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", 30, "Engineering"),
                new Employee(2, "Bob", 28, "Human Resources"),
                new Employee(3, "Charlie", 35, "Engineering"),
                new Employee(4, "Diana", 32, "Finance"),
                new Employee(5, "Ethan", 27, "Human Resources"),
                new Employee(6, "Ethan", 55, "Money Department"),
                new Employee(6, "Abc", 22, "Gen AI Department"),
                new Employee(7, "AbcDEF", 48, "Antigravity Department"),
                new Employee(8, "d2d2", 27, "Selenium  Department")




        );

        Map<String, Long> employeeCountByDepartment = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartmentName,
                        LinkedHashMap::new,
                        Collectors.counting()));

        employeeCountByDepartment.forEach(
                (department, count) -> System.out.println(department + ": " + count));
    }
}
