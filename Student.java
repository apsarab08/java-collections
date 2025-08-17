import java.util.Objects;

public class Student implements Comparable<Student> {
    private int id;
    private String name;
    private float marks;
    private String grade;
    private boolean isPassed;

    public Student(int id, String name, float marks, String grade, boolean isPassed) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.grade = grade;
        this.isPassed = isPassed;
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public float getMarks() {
        return marks;
    }

    public String getGrade() {
        return grade;
    }

    public boolean isPassed() {
        return isPassed;
    }

    // Optional: Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(float marks) {
        this.marks = marks;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void setPassed(boolean isPassed) {
        this.isPassed = isPassed;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Marks: %.2f | Grade: %s | Passed: %b",
                id, name, marks, grade, isPassed);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student s = (Student) o;
        return name.equals(s.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public int compareTo(Student s) {
        return this.name.compareTo(s.name); // TreeSet sorting by name
    }
}