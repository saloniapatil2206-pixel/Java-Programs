public class VehicleManagement {
    public static void main(String[] args){
    car obj=new car();
    bike obj1=new bike();
    obj.displayDetails();
    obj1.displayDetails();
    }
    
}
class vehicle{
    String brand="tata";
    double speed=100.22;
    void displayDetails(){
        System.out.println("Brand:"+brand+" Speed:"+speed);
    }
}
class car extends vehicle{
    int seats=4;
    @Override 
    void displayDetails(){
    System.out.println("Car:"+brand+" Speed:"+speed+" seats: "+seats);
}
}
class bike extends vehicle{
    int engineCC=150;
    @Override 
    void displayDetails(){
        System.out.println("Bike:"+brand+" Speed:"+speed+" engineCC:"+engineCC);
    }
}

