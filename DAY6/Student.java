import java.util.Scanner;
public class Student {
    public static void main(String[] args) {  
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Full Name:");
    String name=sc.nextLine();
    System.out.println("Enter Rollno:");
    int rollno=sc.nextInt();
    System.out.println("Marks:");
    double marks=sc.nextDouble();
    System.out.println("Full name is:"+name);
    System.out.println("rollno:"+rollno);
    System.out.println("Marks:"+marks);
    sc.close();
}
}