import java.util.*;
public class sortedd {
      static boolean findsorted(int arr[])
    {
        boolean s=true;
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]<arr[i-1])
            {

               s=false;
              break;
        }
        }
       
    return s;
    
     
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
         ;

         System.out.println(findsorted(arr));
        }
    
}
