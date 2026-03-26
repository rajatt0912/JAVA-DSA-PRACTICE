import java.util.*;
public class occurence {

          static void countoccur(int arr[],int x)
    {
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==x)
            {
                count++;
            }
        }
        System.out.println("element"+count);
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

           countoccur(arr, x);
         
     }
    }

        
