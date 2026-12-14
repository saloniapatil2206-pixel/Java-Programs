public class StudentMValidation {
    public static void main(String[] args){
        try {
            verify(10);
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }


    }
    static void verify(int marks) throws InvalidMarksException{
        if(0>marks){
                throw new InvalidMarksException("Invalid");
            }
        else if(marks>100){
            throw new InvalidMarksException("Invalid");
        }
        System.out.println("valid");
        
    }
    
}
class InvalidMarksException extends Exception{
    InvalidMarksException(String message){
        super(message);
    }
}
