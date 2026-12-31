import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class Java8FeaturesExample {

    public static void main(String[] args) {
        Department engineering = new Department(1, "Engineering");
        Department humanResources = new Department(2, "Human Resources");
        Department finance = new Department(3, "Finance");

        engineering.addEmployee(new EmployeeDetailsPart1(1, "Alice", 30, 95000));
        engineering.addEmployee(new EmployeeDetailsPart1(2, "Charlie", 35, 110000));
        engineering.addEmployee(new EmployeeDetailsPart1(3, "Grace", 29, 120000));
        humanResources.addEmployee(new EmployeeDetailsPart1(4, "Bob", 28, 62000));
        humanResources.addEmployee(new EmployeeDetailsPart1(5, "Ethan", 27, 58000));
        finance.addEmployee(new EmployeeDetailsPart1(6, "Diana", 32, 88000));
        finance.addEmployee(new EmployeeDetailsPart1(7, "Fatima", 41, 92000));

        List<Department> departments = Arrays.asList(engineering, humanResources, finance);

        departments.forEach(department -> {
            OptionalDouble averageSalary = department.getEmployees().stream()
                    .mapToDouble(EmployeeDetailsPart1::getSalary)
                    .average();

            System.out.print(department.getName() + " average salary: ");
            if (averageSalary.isPresent()) {
                System.out.printf("%.2f%n", averageSalary.getAsDouble());
            } else {
                System.out.println("N/A");
            }
        });
    }
}
