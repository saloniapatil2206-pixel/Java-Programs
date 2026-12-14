public class Person {
    public static void main(String[] args){
        String name;
        int age;
        PersonDetail obj= new PersonDetail("Saloni",20);
        obj.display();
    }  
}
class PersonDetail{
    String name;
    int age;
    PersonDetail(String name,int age){
        this.name=name;
        this.age=age;
    }
    void display(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
