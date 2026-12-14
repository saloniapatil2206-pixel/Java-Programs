public class Calculator {
    public static void main(String[] args){
        int a;
        int b;
        add obj=new add(2,3);
        System.out.println("Addition of two numbers is:"+obj.calculateAdd());
        diff obi=new diff(5,3);
        System.out.println("Difference of two numbers is:"+obi.calculateDiff());
        multi obe=new multi(2,3);
        System.out.println("Multiplication of two numbers is:"+obe.calculateMulti());
        div obn=new div(10,0);
        System.out.println("Division of two numbers is:"+obn.calculateDiv());

    }   
}
class add{
    int a;
    int b;
    add(int a,int b){
        this.a=a;
        this.b=b;
    }
    int calculateAdd(){
        return a+b;
    }
}
class diff{
    int a;
    int b;
    diff(int a,int b){
        this.a=a;
        this.b=b;
    }
    int calculateDiff(){
        return a-b;
    }
}
class multi{
    int a;
    int b;
    multi(int a,int b){
        this.a=a;
        this.b=b;
    }
    int calculateMulti(){
        return a*b;
    }
}
class div{
    int a;
    int b;
    div(int a,int b){
        this.a=a;
        this.b=b;
    }
    
    float calculateDiv(){
        if(b!=0){
        return a/b;
    }
    else{
        System.out.println("Division by zero is not allowed");
        return 0;
    }
    }
}

