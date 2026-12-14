public class Demo {
    static{
        System.out.println("1.Static block");}
    {System.out.println("2.Instance block");}
    Demo(){
    System.out.println("3.Constructor");}

    public static void main(String[] args){
    System.out.println("Main statics");
    new Demo();
    }
}