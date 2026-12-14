import java.util.Scanner;
public class Validate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Rollno:");
        int rollno=sc.nextInt();
        sc.close();
        if(rollno>=0){
            System.out.println(rollno+"is Positive");
            if(rollno<=100){
            System.out.println(rollno+" is valid");
        }
    }
        else{System.out.println(rollno+"is negative");
    }
}
}  
        
    
    

