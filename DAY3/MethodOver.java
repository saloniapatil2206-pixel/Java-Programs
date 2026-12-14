
public class MethodOver {
    public static void main(String[] args) {
        OverLoad obj= new OverLoad();
        obj.addition(10,20);

    }

}
class OverLoad{ //in overloading we have to either change data type in function or increment or dec the paramterer.
    int addition(int a,int b){
        return a+b;}
    double addition(int a,int b,int c){
        return a+b+c;
    }
    double addition(float a, float b, float c){
        return a+b+c;
    }

}



