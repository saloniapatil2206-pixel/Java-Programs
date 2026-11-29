class StudentManagement{
    public static void main(String[] args){
    student s1=new student(), s2=new student();
    s1.setdata("saloni", 1, 90, 80, 70);
    s2.setdata("sneha", 2, 80, 70, 60);
    s1.total();
    s1.percentage();
    s2.total();
    s2.percentage();
    s1.display();
    s2.display();

    }
}
class student{
    String name;
    int rollno;
    double m1,m2,m3;
void setdata(String n,int r,double a,double b,double c
){
    name=n;
    rollno=r;
    m1=a;
    m2=b;
    m3=c;
}
double total(){
    return m1+m2+m3;
}
double percentage(){
    return total()/3;
}
void display(){
    System.out.println("Name: "+name);
    System.out.println("Roll No: "+rollno);
    System.out.println("Total Marks: "+total());
    System.out.println("Percentage: "+percentage()+"%");

}
}