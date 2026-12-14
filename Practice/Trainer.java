import java.util.Scanner;
public class Trainer {
    public static void main(String[] args) {
        
    
    Scanner sc=new Scanner(System.in);
    System.out.println("Name:");
    String name=sc.nextLine();
    System.out.println("salary:");
    float salary1=sc.nextFloat();
    if(salary1<=0){
        System.out.println("invalid");
    }
    System.out.println("working days:");
    int workdays=sc.nextInt();
    if(workdays>31){
        if(workdays<0){
            System.out.println("invalid");
        }
    }
    System.out.println("days present:");
    int presentdays=sc.nextInt();
    if(presentdays<0){
        System.out.println("Invalid");
    }
    System.out.println("approved paid days:");
    int approveddays=sc.nextInt();
    if(approveddays<0){
        System.out.println("Invalid");
    }
    float PayableDays=0f;
    PayableDays=presentdays+approveddays;
    if(PayableDays>workdays){
        System.out.println("invalid");
    }
    float dailyRate;
    dailyRate=salary1/workdays;
    float limit=75/100*workdays;
    float penaulty=2/100*salary1;
    float salary2=salary1;
    if(PayableDays<limit){
        salary2=salary1-penaulty;
        System.out.println(salary2);
    }
    float GrossPayable=dailyRate*PayableDays;
    float finalPayable=GrossPayable-penaulty;
    if(finalPayable<0){
        System.out.println("Invalid");
    }

    System.out.println("name: "+name);
    System.out.println("salary before penaulty: "+salary1);
    System.out.println("working days: "+workdays);
    System.out.println("present days: "+presentdays);
    System.out.println("Approved paid leaves: "+approveddays);
    System.out.println("Payable days: "+PayableDays);
    System.out.println("Daily Rate: "+dailyRate);
    System.out.println("if penaulty then after salary: "+salary2);
    System.out.println("Gross Payable: "+GrossPayable);
    System.out.println("Final Payable: "+finalPayable);

    
}
}
