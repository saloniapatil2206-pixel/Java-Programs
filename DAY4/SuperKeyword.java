public class SuperKeyword {
    public static void main(String[] args) {
        Derived obj=new Derived(10,20,30,40);
        obj.display();
    }
    
}
class Base{
    Base(){
        System.out.println("Inside base default constructor");
    }
    Base(int x,int y){
        System.out.println("Inside base parameterized constructor");
    }
    void display(){
        System.out.println("Inside display");
    }
}
class Derived extends Base{
    Derived(){
        System.out.println("inside Derived default constructor");
    }
    Derived(int x,int y,int a,int b){
        super(a,b);
        System.out.println("inside derived parametrized constructor");
    }
    void display(){
        super.display();
        System.out.println("inside derived display");
    }
}
