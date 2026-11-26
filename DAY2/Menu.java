// simple menu with options 1-4 for add sub multi and divide using switch case
class menu{
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Menu:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        int choice = sc.nextInt();  
        switch(choice){
            case 1:
                System.out.println("Enter two numbers for addition:");
                int a1=sc.nextInt();
                int b1=sc.nextInt();    
                System.out.println("Sum: "+(a1+b1));
                break;
            case 2:
                System.out.println("Enter two numbers for subtraction:");
                int a2=sc.nextInt();
                int b2=sc.nextInt();
                System.out.println("Difference: "+(a2-b2));
                break;
            case 3:
                System.out.println("Enter two numbers for multiplication:");
                int a3=sc.nextInt();
                int b3=sc.nextInt();
                System.out.println("Product: "+(a3*b3));
                break;
            case 4:
                System.out.println("Enter two numbers for division:");
                int a4=sc.nextInt();
                int b4=sc.nextInt();
                if(b4==0){
                    System.out.println("Cannot divide by zero");
                }
                else {
                    System.out.println("Quotient: "+(a4/b4));
                }
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}