import java.util.Objects;

public class Employee implements Comparable<Employee> {
    private int id;
    private String name;
    private float salary;
    private String grade;
    private boolean isActive;

    public Employee(int id, String name, float salary, String grade, boolean isActive) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.grade = grade;
        this.isActive = isActive;
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public float getSalary() {
        return salary;
    }

    public String getGrade() {
        return grade;
    }

    public boolean isActive() {
        return isActive;
    }

    // Optional: Setter methods (if updates are needed)
    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Salary: %.2f | Grade: %s | Active: %b",
                id, name, salary, grade, isActive);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee e = (Employee) o;
        return name.equals(e.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public int compareTo(Employee e) {
        return this.name.compareTo(e.name); // TreeSet sorting by name
    }
}