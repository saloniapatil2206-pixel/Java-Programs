public class BankAccount {
    public static void main(String[] args){
    account obj=new account (1234,"saloni",1000);
    obj.deposit(500);
    obj.withdraw(200);
    obj.display();
    }
    
}
class account{
    int accno;
    String name;
    private double balance;
    account(int accno,String name,double balance){
        this.accno=accno;
        this.name=name;
        this.balance=balance;
    }
    void deposit(double amount){
        balance+=amount;
        System.out.println("Deposited: "+amount);
    }
    void withdraw(double amount){
        if(balance>=amount){
            balance-=amount;
            System.out.println("Withdrawn: "+amount);
        }else{
            System.out.println("Insufficient balance");
        }
    }
    void display(){
        System.out.println("Balance: "+balance);
    }
}
