class Student{
int rollno=101;
String name="Priya";
String department="AI&ML";
int marks=85;
void display(){
System.out.println("Student Details");
System.out.println("Roll No:"+rollno);
System.out.println("Name:"+name);
System.out.println("Department:"+department);
System.out.println("Marks:"+marks);
}
}
public class StudentManagement{
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();
}
}