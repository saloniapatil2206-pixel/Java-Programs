public class Finally {
    public static void main(String[] args) {
        try{
            System.out.println("oprning operation");
            int ans=10/2;
            System.out.println(ans);
        }catch (ArithmetiException e) {
            System.out.println("calculation failed");

        }
        finally{
            System.out.println("Cleanup step");
        }
    }
    
}
