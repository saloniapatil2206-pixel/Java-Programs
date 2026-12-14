public class StaticInstance {
    public static void main(String[] args) {
    Details a=new Details(1);
    Details b=new Details(2);
    Details c=new Details(3);
    b.rollno=4;
    System.out.println(a.rollno);
    System.out.println(b.rollno);
    System.out.println(c.rollno);
    System.out.println(a.collegeName);
    System.out.println(b.collegeName);
    System.out.println(c.collegeName);
    b.collegeName="SIES";
    System.out.println(a.collegeName);
    System.out.println(b.collegeName);
    System.out.println(c.collegeName); 
    }
    static {
        System.out.println("college name is SCOE");
        }
    {
        System.out.println("StudName is Saloni");
    }
    
    
}
class Details{
    static String collegeName="SCOE";
    int rollno=22;
    Details(int rollno){
        this.rollno=rollno;
        

    }
    
}
