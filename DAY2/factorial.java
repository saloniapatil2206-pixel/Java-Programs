public class factorial {
    public static void main(String[] args) {
        java.util.Scanner sc= new java.util.Scanner (System.in); 
        System.out.println("Enter number:");// Number to calculate factorial
        int num = sc.nextInt();
        int factorial = 1;

        for (int i = 1; i <= num; i++) {
            factorial *= i;
        }

        System.out.println("Factorial of " + num + " is: " + factorial);
    }
    
}
