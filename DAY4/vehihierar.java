public class vehihierar {
    public static void main(String[] args) {
    car obj=new car();
    Bike obj1=new Bike();
    obj1.display();
    obj.display();
    }
    
}
class vehicle{
    String brand="Hyundai";
    float speed=120.4f;
    void display(){
        System.out.println("brand:"+brand+"speed:"+speed);
    }
}
class car extends vehicle{
    void display2(){
        System.out.println("car:"+brand+"speed:"+speed);
    }
}
class Bike extends vehicle{
    void display3(){
        System.out.println("bike:"+brand+"speed:"+speed);
    }
}