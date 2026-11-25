public class LogicalOperators {
    public static void main(String[] args) {
        boolean hasRegistration=true;
        boolean hasPaidFees=true;
        boolean eligible= hasRegistration && hasPaidFees;
        System.out.println(eligible);

    }
    
}
