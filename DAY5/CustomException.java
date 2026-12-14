public class CustomException {
    public static void main(String[] args){
        BankAccount account=new BankAccount();
        try{account.withdraw(6000);
        }catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
    }}
        class InsufficientBalanceException extends Exception{
            public InsufficientBalanceException(String message){
                super(message);
            }
        }
        class BankAccount{
            private double balance=5000;
            public void withdraw(double amount) throws InsufficientBalanceException{
                if(amount<=0){
                    throw new IllegalArgumentException("Amount must be greater than zero");
                }
                if(amount>balance){
                    throw new InsufficientBalanceException("insufficient balance. Available:"+balance);
                }
                balance-=amount;
                System.out.println("withdrawal successful. balance:"+balance);
            }
        }
    
