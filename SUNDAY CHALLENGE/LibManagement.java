public class LibManagement {
    public static void main(String[] args){
    book obj=new book(2,"friends","Sayali",true);
    obj.issueBook();
    obj.returnBook();
    }
    
}
class book{
    int id;
    String title;
    String author;
    boolean IsAvailable;
    book(){
        id=1;
        title="forever";
        author="Saloni";
        IsAvailable=true;

    }
    book(int id,String title,String author,boolean IsAvailable){
        this.id=id;
        this.title=title;
        this.author=author;
        this.IsAvailable=IsAvailable;
    }
    void issueBook(){
        if(IsAvailable){
            IsAvailable=false;
            System.out.println("book is issued");}
        else 
            {System.out.println("Already issued");}
    }
    void returnBook(){
        if(!IsAvailable){
            IsAvailable=true;
            System.out.println("Book Returned");}
        else{
            System.out.println("book not returned");
        }     
    }

}