public class PolymorphismRuntime {
    public static void main(String[] args){
        animal a1=new Dog();
        animal a2=new Cat();
        a1.sound();
        a2.sound();

    }
    
}
class animal{
    void sound(){
        System.out.println("Animal sound");
    }
}
class Dog extends animal{
    void sound(){
        System.out.println("Dog barks");
    }
}
class Cat extends animal{
    void sound(){
        System.out.println("Cat Meows");
    }
}