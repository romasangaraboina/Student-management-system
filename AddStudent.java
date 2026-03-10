import java.util.*;

public class AddStudent {

static ArrayList<Student> students = new ArrayList<>();

public static void add(){

Scanner sc=new Scanner(System.in);

System.out.print("Enter ID: ");
int id=sc.nextInt();

System.out.print("Enter Name: ");
String name=sc.next();

System.out.print("Enter Marks: ");
int marks=sc.nextInt();

students.add(new Student(id,name,marks));

System.out.println("Student Added");

}

}