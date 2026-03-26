import java.util.*;
public class sortzeroes {


    static void print(int []arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println( arr[i]);
        }
    }
   static void dosort(int arr[])
    {
        int count =0;
       for(int i=0 ;i<arr.length;i++)
       {
        if(arr[i]==0)
        {
            count++;
        }
       }
        for(int i=0;i<arr.length;i++)
        {
            if(i<count)
            {
                arr[i]=0;
            }
            else{
                arr[i]=1;
            }
            
        }
    
     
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
         dosort(arr);
         System.out.println("sorted5");
         print(arr);
    
}
}
