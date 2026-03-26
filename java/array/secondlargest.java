import java.util.*;
public class secondlargest {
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
    static  int findsecondmx(int arr[])
     {
      int y=findmaximum(arr)   ;  
         for(int i=0;i<arr.length;i++)
         {

            
            

            if(arr[i]==y)
            {
               arr[i]=Integer.MIN_VALUE;

            }
        }
        int change=findmaximum(arr);
        return change;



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
        findsecondmx(arr);
       
         
        }
}
    

