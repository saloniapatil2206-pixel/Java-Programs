public class AreaCalculator {
    public static void main(String[] args) {
    square obj=new square();
    obj.sqarea(); 
    rectangle obj1=new rectangle();
    obj1.recarea();
    circle obj2=new circle();
    obj2.cirarea();   
    }
}
class area{
    int radius=20;
    int length=25;
    int breadth=30;
}
class square extends area{
    void sqarea(){
        int sqarea=0;
    sqarea=length*length;
    System.out.println("Area of square is: "+sqarea);
    }
}
class rectangle extends area{
    void recarea(){
        int recarea=0;
        recarea=length*breadth;
        System.out.println("Area of rectangle is: "+recarea);
    }
}
class circle extends area{
    void cirarea(){
        double cirarea=0;
        cirarea=3.14*radius*radius;
        System.out.println("Area of circle is: "+cirarea);
    }
}

