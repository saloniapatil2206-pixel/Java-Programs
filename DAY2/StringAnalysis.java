//take a string and analyze it for length and print its length, uppercase version, lowercase version, and whether it contain word "Java"
public class StringAnalysis {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        int length = input.length();
        String uppercase = input.toUpperCase();
        String lowercase = input.toLowerCase();
        boolean containsJava = input.contains("Java");

        System.out.println("Length of the string: " + length);
        System.out.println("Uppercase version: " + uppercase);
        System.out.println("Lowercase version: " + lowercase);
        System.out.println("Contains the word 'Java': " + containsJava);

        sc.close();
    }   
    
}
