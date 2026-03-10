import java.util.*;

public class Main {

public static void main(String[] args){

Scanner sc=new Scanner(System.in);

ArrayList<Student> students=new ArrayList<>();

int choice;

do{

Menu.show();

choice=sc.nextInt();

if(choice==1){
AddStudent.add();
}

else if(choice==2){
ViewStudents.view(students);
}

else if(choice==3){
UpdateStudent.update(students);
}

else if(choice==4){
DeleteStudent.delete(students);
}

}while(choice!=5);

}

}