public class EmployeeDetails1 {

    private int id;
    private String name;
    private int age;
    private String departmentName;
    private double salary;

    public EmployeeDetails1() {
    }

    public EmployeeDetails1(int id, String name, int age, String departmentName, double salary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.departmentName = departmentName;
        this.salary = salary;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
