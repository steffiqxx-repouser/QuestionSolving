import java.util.ArrayList;
import java.util.List;

public class Department {

    private int id;
    private String name;
    private List<EmployeeDetailsPart1> employees = new ArrayList<>();

    public Department(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addEmployee(EmployeeDetailsPart1 employee) {
        employees.add(employee);
        employee.setDepartment(this);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<EmployeeDetailsPart1> getEmployees() {
        return employees;
    }

    public void setEmployees(List<EmployeeDetailsPart1> employees) {
        this.employees = employees;
    }
}
