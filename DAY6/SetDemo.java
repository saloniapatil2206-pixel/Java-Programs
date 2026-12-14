import java.util.HashSet;
import java.util.Set;
import java.util.Iterator;
public class SetDemo {
    public static void main(String[] args){
        Set<String> courses=new HashSet<>();
        System.out.println(courses.add("Java"));
        System.out.println(courses.add("Python"));
        System.out.println(courses.add("Java"));
        System.out.println("Set:"+courses);
        System.out.println("Contains java:"+courses.contains("Java"));
        System.out.println("Count:"+courses.size());
        Iterator<String> iterator=courses.iterator();
        while(iterator.hasNext()){
        String course=iterator.next();
        System.out.println(course);
        }

    }
    
}
