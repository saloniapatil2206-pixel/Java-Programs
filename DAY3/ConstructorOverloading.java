// product class with three constructors:no-arg,one parameter for name and two parameter for name and price
public class ConstructorOverloading {
    public static void main(String[] args) {
        Product p1=new Product();
        Product p2=new Product("Laptop");
        Product p3=new Product("Mobile",10000);
        p1.display();
        p2.display();
        p3.display();
    }
}
class Product{
    String name;
    int price;
    Product(){
        System.out.println("No-arg constructor");
    }
    Product(String name){
        this.name=name;
        System.out.println("One parameter constructor");
    }
    Product(String name,int price){
        this.name=name;
        this.price=price;
        System.out.println("Two parameter constructor");
    }
    void display(){
        System.out.println("Name: "+name+" Price: "+price);
    }
}