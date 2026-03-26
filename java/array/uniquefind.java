import java.util.*;
public class uniquefind {

    static  int finduniquee(int arr[])
     {
       
         for(int i=0;i<arr.length;i++)
         {
            for(int j=i+1;j<arr.length;j++)
            {
            
            

            if(arr[i]==arr[j])
            {
                arr[i]=-1;
                arr[j]=-1;

            }
        }
    }
    int t=-1;
       for(int i=0;i<arr.length;i++)
       {
        if(arr[i]>0)
        {
         t =arr[i];
        
           
        }
    }  

    return t;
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
         
         System.out.println( "unique"+finduniquee(arr));
         
         
        }
}
    

