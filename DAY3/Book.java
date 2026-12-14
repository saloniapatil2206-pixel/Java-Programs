//bookdetails and initialize all feilds using a parameterized constructor and display the details using a method.
public class Book {
    public static void main(String[] args){
        String title;
        String author;
        int price;
        bookDetails obj= new bookDetails("Nilofar Tamboli","frnds forever",1000);
        obj.display();
    }
    
}
class bookDetails{
    String title;
    String author;
    int price;
    bookDetails(String title,String author,int price){
        this.title=title;
        this.author=author;
        this.price=price;
    }
    void display(){
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }
}
