import java.util.*;
public class rotate {
    static void printarray(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
     static  int []  dorotate(int arr[],int x)
    {
        int n =arr.length;
       int ans[]=new int[n];
       int j=0;
       x=x%n;


       for(int i=n-x;i<n;i++)
       {
        ans[j++]=arr[i];
       }
      

       for(int i=0;i<=(n-x)-1;i++)
       {
        ans[j++]=arr[i];
       }
       return ans;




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
             int[] ans= dorotate(arr, x);


             System.out.println("after");
             printarray(ans);
      
        }
}
