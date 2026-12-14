
public class Addition {
    public static void main(String[] args) {
        int sum=0;
        Arithmetic obj=new Arithmetic(30,40);
        sum=obj.addition(10,20);
        System.out.println("Addition of two no.s is:"+sum);
    }
    
}
class Arithmetic{
    int multipy=1;
    Arithmetic(){
        System.out.println("the defalut constructor");
    }
    Arithmetic(int x,int y){
        System.err.println("Parameterised constructor");
    }
int addition(int a,int b){
    return a+b;
}


}
