public class PositiveNumValidator {
    public static void main(String[] args){
        try{
            verify(-9);
        }catch(InvalidNumException e){
            System.out.println(e.getMessage());
        }

    }
    static void verify(int num)throws InvalidNumException{
        if(num<0){
            throw new InvalidNumException("num is negative");
        } 
            System.out.println("num is positive");
    }
    
}
class InvalidNumException extends Exception{
    InvalidNumException(String message){
    super(message);}

}

