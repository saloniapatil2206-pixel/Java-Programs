
public class Employee {
    public static void main(String[] args) {
        int empid;
        String name;
        int salary;
        employeedetail1 obj= new employeedetail1(1,"Sachin",5);
        obj.display();
        employeedetail2 obi= new employeedetail2(2,"Saloni",1000);
        obi.display();
    }
}
class employeedetail1{
        int empid;
        String name;
        int salary;
        employeedetail1(int empid, String name,int salary) {
            this.empid=empid;
            this.name=name;
            this.salary=salary;}
        void display(){
            System.out.println("empid id: "+empid+" name is "+name+" salary is "+salary);

    }
}
class employeedetail2{
        int empid;
        String name;
        int salary;
        employeedetail2(int empid, String name,int salary) {
            this.empid=empid;
            this.name=name;
            this.salary=salary;}
        void display(){
            System.out.println(" empid id: "+empid+" name is "+name+" salary is "+salary);
        }
    }
