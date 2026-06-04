import java.util.ArrayList;
import java.util.List;

public class Instructor extends Person{
    private String department;
    private List<Student> students= new ArrayList<>();

    public Instructor(String name, int id, int age, String email, String gender, int phoneNumber, String department) {
        super(name, id, age, email, gender, phoneNumber);
         this.department= department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
