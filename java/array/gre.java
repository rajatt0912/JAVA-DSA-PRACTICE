import java.util.*;

public class gre{
    
    static  void findoccurences(int arr[],int t) {
        int count=0;
         for(int i=0;i<arr.length;i++)
         {
            if(arr[i]>t)
            {
               count++;
            }

         }
         System.out.println( "greater number are"+count); 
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
        
         
         System.out.println("eenter t");
         int t=sc.nextInt();
         findoccurences(arr,t);
        
        }
    }





         
 
     
