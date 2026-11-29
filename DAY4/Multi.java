public class Multi {
    public static void main(String[] args) {
    manager obj=new manager();
    obj.display();    
    }
}
class person{
    String name="saloni";
    void display(){
        System.out.println("Name is:"+name);
    }
}
class emp extends person{
    int id=20;
    int salary=2000;
    void display(){
        System.out.println("Name is"+name+" id is:"+id+" salary is: "+salary);
    }
}
class manager extends emp{
    String Impression="good";
    void display(){
        System.out.println("Name is"+name+" id is:"+id+" salary is: "+salary+"Impression is:"+Impression);
    }

}