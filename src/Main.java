import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static  String name;
    static int age;
    static int id;
    static String  gender;
    static String email;
    static int   phone;
    public static void main(String[] args) {

        EducationSystem education= new EducationSystem();
        Scanner sc =new Scanner(System.in);
        System.out.println(" *****WELCOME TO EDUCATION BASED SYSTEM*******");
        System.out.print(" 1.registration of student");
        System.out.print(" 2.registration of courses");
        System.out.print(" 3.registration of instructors");
        System.out.print("4.Student enrollment ");
        System.out.println(" 5.assigning grades to student");
        System.out.println("6.view all student");
        System.out.println("7.view  all courses");
        System.out.println("8. student  performance ");
        int choice= sc.nextInt();
        switch (choice){
            case 1:
                System.out.println(" 1.registration of student");
                menu();
                System.out.println("enter your regNumber");
                int regNumber= sc.nextInt();
                System.out.println(" enter student Marks");
                double studentMarks= sc.nextDouble();
                Student student=new Student(name,id,age,email,gender,phone,regNumber,studentMarks);
                education.registeringStudent(student);

        }


    }
    public static void menu(){
        Scanner sc= new Scanner(System.in);
        System.out.println(" enter your name:");
          name= sc.next();
        System.out.println(" enter your id:");
         id= sc.nextInt();
        System.out.println(" enter yor age:");
         age= sc.nextInt();
        System.out.println(" enter your email:");
        String email= sc.next();
    }

}