import java.util.Scanner;
public class UserInput {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Full name:");
        String name=sc.nextLine();
        System.out.println("Enter age:");
        int age=sc.nextInt();
        System.out.println("Percentage:");
        double percentage=sc.nextDouble();
        
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println("Percentage:"+percentage);
        sc.close();
    }
}
