import java.util.*;
public class maximum {
   
    static  int findmaximum(int arr[])
     {
      int x=Integer.MIN_VALUE;       
         for(int i=0;i<arr.length;i++)
         {
            
            

            if(arr[i]>x)
            {
               x=arr[i];

            }
        }
        System.out.println(x);
        return x;
    }
    static  int findminimum(int arr[])
     {
      int y=Integer.MAX_VALUE;       
         for(int i=0;i<arr.length;i++)
         {
            
            

            if(arr[i]<y)
            {
               y=arr[i];

            }
        }
        System.out.println(y);
        return y;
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
         
        findmaximum(arr);
        findminimum(arr);
         
        }
}
