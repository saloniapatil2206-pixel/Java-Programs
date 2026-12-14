public class MultipleCatch {
    public static void main(String[] args){
        try{
            int[] values={10,20};
            System.out.println(values[5]);
        }
        catch
        (ArithmeticException e){
            System.out.println("Cant divide by zero.");}
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("invalid array position");
        }catch(Exception e){
            System.out.println("Some other problem");
        }

    }
    
}
