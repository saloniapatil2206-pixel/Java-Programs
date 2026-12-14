class TryCatch{
    public static void main(String[] args) {
        try
        {
            int res=10/0;
            System.out.println(res);
        }catch
        (ArithmeticException e){
            System.out.println("Cant divide by zero.");
        }
        System.out.println("Program continues");
    }
}