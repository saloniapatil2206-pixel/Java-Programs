class MultilevelInheritance{
    public static void main(String[] args) {
    Derived1 obj= new Derived1();
    obj.fun();
    int res= obj.num2;
    }
}
class Base{
int num1=10;
protected int num2=20;
void display(){
    System.out.println("inside display");
}
void fun(){
    System.out.println("inside fun");
}
}
class Derived extends Base{
int num3=30;
int num4=40;
void display2(){
    System.out.println("inside display 2"+num2);
}
void fun2(){
    System.out.println("inside fun 2");
}
}
class Derived1 extends Derived{
    int num=50;
    void display3(){
        System.out.println("inside display3"+num3);
    }
}
