import java.util.HashMap;
import java.util.List;
import java.util.Map;

public  class EducationSystem {

    // collection to be used
    Map<Integer,Student>students= new HashMap<>();
    Map<Integer,Instructor>instructors= new HashMap<>();
    Map< Integer,Course>courses= new HashMap<>();


    // registering student
    public void registeringStudent(Student student){
        students.put(student.getId(),student);
        if( students.containsValue(student.getId())){
            System.out.println(" duplicate id");
        }
        else {
            System.out.println(student.getName()+" successfully registered");
        }
    }
}
