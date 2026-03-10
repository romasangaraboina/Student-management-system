import java.util.*;

public class DeleteStudent {

public static void delete(ArrayList<Student> students){

Scanner sc=new Scanner(System.in);

System.out.print("Enter ID to delete: ");
int id=sc.nextInt();

students.removeIf(s -> s.id==id);

System.out.println("Student removed");

}

}