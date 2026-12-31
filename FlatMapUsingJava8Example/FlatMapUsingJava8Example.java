import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapUsingJava8Example {

    public static void main(String[] args) {
        Department engineering = new Department(1, "Engineering");
        engineering.getEmployees().addAll(Arrays.asList(
                new Employee(1, "Alice", 95000),
                new Employee(2, "Bob", 78000)));

        Department finance = new Department(2, "Finance");
        finance.getEmployees().addAll(Arrays.asList(
                new Employee(3, "Carol", 88000),
                new Employee(4, "Dan", 80000)));

        List<Department> departments = Arrays.asList(engineering, finance);

        List<String> highEarners = departments.stream()
                .flatMap(department -> department.getEmployees().stream())
                .filter(employee -> employee.getSalary() > 80_000)
                .map(Employee::getName)
                .collect(Collectors.toList());

        highEarners.forEach(System.out::println);
    }
}
