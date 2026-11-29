class Demo{
    public static void main(String[] args) {
    int res=0;
    int res2=0;
    Demo1 obj=new Demo1();
    Demo2 obj2=new Demo2();
    res=obj.num1;
    res2=obj2.num3; 
    }
}
class Demo1{
int num1=10;
int num2=20;
void display(){
    System.out.println("inside display");
}
void fun(){
    System.out.println("inside fun");
}
}
class Demo2{
int num3=30;
int num4=40;
void display2(){
    System.out.println("inside display 2");
}
void fun2(){
    System.out.println("inside fun 2");
}
}