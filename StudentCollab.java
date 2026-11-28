import java.util.Scanner;
class Student{
int rollno;
String name;
String department;
int marks;
void getDetails(){
Scanner sc=new Scanner(System.in);
System.out.println("Enter roll no:");
rollno=sc.nextInt();
sc.nextLine();
System.out.println("Enter Name:");
name=sc.nextLine();
System.out.println("Enter Department:");
department=sc.nextLine();
System.out.println("Marks:");
marks=sc.nextInt();
}
void displayDetails(){
System.out.print("\n Student Details");
System.out.print("Roll no:"+rollno);
System.out.print("Name:"+name);
System.out.print("Department:"+department);
System.out.print("Marks:"+marks);
}
}
public class StudentCollab{
public static void main(String[] args){
Student s1=new Student();
s1.getDetails();
s1.displayDetails();
}
}