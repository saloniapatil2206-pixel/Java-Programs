import java.util.Scanner;
public class academy {
    public static void main(String[] args) {
        float ticket=0f;
        float discount1= 5/100f;
        float discount2= 10/100f;
        float GST=18/100f;
        float total=0f;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Participant name:");
        String name=sc.nextLine();
        if(name.isEmpty()){
            System.out.println("invalid");
        }
        System.out.println("Enter seat count:");
        int count=sc.nextInt();
        if(count<=20){
            if(count>=1){
                System.out.println("valid");
            }
            else{System.out.println("invalid");}
        }
        else{System.out.println("invalid");}
        System.out.println("Enter ticket category:");
        System.out.println("1.Student");
        System.out.println("2.Professional");
        int category=sc.nextInt();
        if(category==1){
            System.out.println("Student category");
            ticket=1200;
        }
        else if(category==2){
            System.out.println("Professional category");
            ticket=2000;
        }
        else{
            System.out.println("Invalid number");
        }
        System.out.println("Enter Early bird status:Y/N");
        Boolean early=sc.nextBoolean();
        if(early){
            System.out.println("early bird discount");
            total=ticket-(ticket*discount2);   
        }
        else{
            total=ticket;
        } 
        if(count>=5){
            total=total-ticket*discount1;
        }
        else{
            total=total;
        }
        System.out.println(ticket);
        total=total*count;
        System.out.println(total);
        float subtotal=total+total*GST;
        
        System.out.println("total after GST"+subtotal);   
        System.out.println(name);
        System.out.println(count);
        System.out.println(category);
        System.out.println(early);
    }

    
}
