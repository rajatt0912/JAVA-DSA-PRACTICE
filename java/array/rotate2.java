import java.util.*;
public class rotate2 {
    static void printarray(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    static void reverseArray(int[] arr, int i,int j) {
     
        while (i < j) {
            
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            
            i++;
            j--;
        }
    }

     static  void dorotate(int arr[],int x)
    {
        int n=arr.length;
        x=x%n;
        reverseArray(arr, 0, n-x-1);
        reverseArray(arr,n-x,n-1);
        reverseArray(arr, 0, n-1);
     }


     public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter size");
        int n=sc.nextInt();

         int arr[]= new int[n];
         System.out.println("enter value");
         for( int i=0;i<arr.length;i++)
         {
            arr[i]=sc.nextInt();
         }
         System.out.println("enter x");
         int x=sc.nextInt();

         System.out.println("original");
         printarray(arr);

         dorotate(arr, x);

         System.out.println("after rotate");

         printarray(arr);
        }
}
