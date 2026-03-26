import java.util.*;
public class addarray {
    static  void findoccurences(int arr[],int t) {
        int aaa=0;
         for(int i=0;i<arr.length;i++)
         {
            for(int j=i+1;j<arr.length;j++)
            {
            if(arr[i]+arr[j]==t)
            {
                aaa++;

            }
        }
    }System.out.println(aaa);
    
         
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
         System.out.println("enter t");
         int t =sc.nextInt();
        findoccurences(arr, n);
         
         
        }
    }
    
     
