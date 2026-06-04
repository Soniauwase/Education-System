import java.util.ArrayList;
import java.util.List;

public class Student extends  Person{
    private  int regNumber;
    private double studentMarks;
    private List<Instructor>instructors= new ArrayList<>();
    public Student(String name, int id, int age, String email, String gender, int phoneNumber, int  regNumber, double studentMarks) {
        super(name, id, age, email, gender, phoneNumber);
         this.regNumber=regNumber;
         this.studentMarks= studentMarks;
    }

    public int getRegNumber() {
        return regNumber;
    }

    public void setRegNumber(int regNumber) {
        this.regNumber = regNumber;
    }

    public double getStudentMarks() {
        return studentMarks;
    }

    public void setStudentMarks(double studentMarks) {
        this.studentMarks = studentMarks;
    }

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }
}
