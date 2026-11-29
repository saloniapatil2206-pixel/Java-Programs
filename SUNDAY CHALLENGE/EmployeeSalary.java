class EmployeeSalary {
    public static void main(String[] args){
    employee obj=new employee(1,"sayali",10000);
    System.out.println("salary: "+obj.CalculateSalary());
    System.out.println("salary with bonus: "+obj.CalculateSalary(500));

    }
    
}
class employee{
    int id=2;
    String name="saloni";
    double salary=10000 ;
    employee(){
        System.out.println("inside default constructor");
        System.out.println("id: "+id+" name: "+name+" salary: "+salary);
    }
    employee(int id,String name,double salary){
        System.out.println("inside parameterized constructor");
        System.out.println("id: "+id+" name: "+name+" salary: "+salary);
    }
    double CalculateSalary(){
        return salary;
    }
    double CalculateSalary(double bonus){
        return salary+bonus;
    }

}