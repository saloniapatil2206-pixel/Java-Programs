
public class Rectangle {
    public static void main(String[] args) {
        int length;
        int breadth;
        area obj= new area(10,20);
        perimeter obi = new perimeter(10,20);
        System.out.println(obj.calculateArea());
        System.out.println(obi.calculatePerimeter());

    }
    
}
class area{
    int length;
    int breadth;
    area(int length,int breadth){
        this.length=length;
        this.breadth=breadth;}
    double calculateArea(){
        return length*breadth;

    }   


}
class perimeter{
    int length;
    int breadth;
    perimeter(int length,int breadth){
        this.length=length;
        this.breadth=breadth;
    }
    double calculatePerimeter(){
        return (2*length)+(2*breadth);
    }
}
