
public class Student {
    public static void main(String[] args) {
        String name;
        int rollno;
        String branch;
        StudentResult obj= new StudentResult("saloni",22,"computer");
        obj.display();
    }
}
    class StudentResult{
        String name;
        int rollno;
        String branch;
        StudentResult(String name,int rollno, String branch){
            this.name=name;
            this.rollno=rollno;
            this.branch=branch;
        }
    void display(){
        System.out.println("name is "+name);
        System.out.println("rollno is "+rollno);
        System.out.println("branch is  "+branch);

    }


            
        
    }
    

