public class Static {
    public static void main(String[] args){
    Student.showInstitute();
    Student a=new Student(101);
    Student b=new Student(102);
    a.rollno=30;
    System.out.println(a.rollno);
    System.out.println(b.rollno);
    System.out.println(a.institute);
    a.institute="xyz";
    System.out.println(a.institute);
    System.out.println(b.institute);
    }
}
class Student{
    static String institute="The Tech Forge Acadamy";
    int rollno;
    Student(int rollno){
        this.rollno=rollno;}
    static void showInstitute(){
        System.out.println(institute);

    
    }
}