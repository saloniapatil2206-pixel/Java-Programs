public class ShapeArea {
    public static void main(String[] args) {
        shape obj=new Circle(5);
        System.out.println("Area of circle is:"+obj.calculateArea());
        obj=new Rectangle(10,20);
        System.out.println("Area of triangle is"+obj.calculateArea());
        obj=new Triangle(5,10);
        System.out.println("Area of triangle is"+obj.calculateArea());
    }
    
}
class shape{
    double calculateArea(){
        return 0;
    }
}
class Circle extends shape{
    double radius;
    Circle(double radius){
        this.radius=radius;
    }
    @Override 
    double calculateArea(){
        return 3.14*radius*radius;
    }
}
class Rectangle extends shape{
    double l,b;
    Rectangle(double l,double b){
        this.l=l;
        this.b=b;
    }
    @Override 
    double calculateArea(){
        return l*b;
    }
}
class Triangle extends shape{
    double b,h;
    Triangle(double b,double h){
        this.b=b;
        this.h=h;
    }
    @Override 
    double calculateArea(){
        return 0.5*b*h;
    }
}