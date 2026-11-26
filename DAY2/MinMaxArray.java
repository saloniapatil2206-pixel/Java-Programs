//min max of an array
public class MinMaxArray {
    public static void main(String[] args){
        java.util.Scanner sc=new java.util.Scanner (System.in);
        System.out.println("Enter no. of element in array");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elemwents of array");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int min=arr[0];
        int max=arr[0];
        for(int i=1;i<n;i++){
            if(arr[i]<min){
                min=arr[i];
            }
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("Minimum element: " + min);
        System.out.println("Maximum element: " + max);
    }
    
}
