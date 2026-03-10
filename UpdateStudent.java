import java.util.*;

public class ViewStudents {

public static void view(ArrayList<Student> students){

for(Student s:students){

System.out.println(s.id+" "+s.name+" "+s.marks);

}

}

}