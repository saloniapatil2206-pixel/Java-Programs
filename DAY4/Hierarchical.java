public class Hierarchical {
    public static void main(String[] args) {
    rectangle obj=new rectangle();
    circle obj1=new circle();
    obj.describe();
    }
    
}
class shape{
    void describe(){
        System.out.println("I am a shape");
    }
}
class circle extends shape{
    void drawCircle(){
        System.out.println("Drawing circle");
    }
}
class rectangle extends shape{
    void drawRectangle(){
        System.out.println("Drawing Rectangle");
    }
}