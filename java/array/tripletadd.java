import java.util.*;
public class tripletadd {
    static  int findoccurences(int arr[],int b)
     {
        int aaa=0;
         for(int i=0;i<arr.length;i++)
         {
            for(int j=i+1;j<arr.length;j++)
            {
                for(int k=j+1;k<arr.length;k++)
                {
            

            if(arr[i]+arr[j]+arr[k]==b)
            {
                aaa++;

            }
        }
    }
}
System.out.println(aaa);
                    return aaa;
    
         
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
         System.out.println("enter b");
         int b =sc.nextInt();
        findoccurences(arr, b);
         
         
        }
    }
