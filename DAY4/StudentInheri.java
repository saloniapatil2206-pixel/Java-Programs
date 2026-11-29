class StudentInheri{
    public static void main(String[] args) {
    Student obj= new Student();
    obj.display();    
    }
}
class person{
    String name="saloni";
    int age=20;
    void display(){
        System.out.println("name is"+name+""+"age is "+age);
    }
}
class Student extends person{
    int rollno=22;
    String branch="comp";
    void display(){
        System.out.println("name is"+name+"age is"+age+"Rollno is: "+rollno+" Branch is:"+branch);
    }
}