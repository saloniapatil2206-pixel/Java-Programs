//searching an element in an array and printing its index
public class Search {
    public static void main(String[] args) {
        java.util.Scanner sc= new java.util.Scanner (System.in);
        System.out.println("Enter no. of elements");
        int n= sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter elements in array");
        for (int i=0;i<n;i++){
        arr[i]=sc.nextInt();}
        System.out.println("Enter the element to search");
        int target=sc.nextInt();
        int index=-1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }
    }
}
