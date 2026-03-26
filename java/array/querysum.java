import java.util.Scanner;
public class querysum {
      static int[] prefixarray(int[] arr)
             {
                 for(int i=1;i<=arr.length;i++)
                {
                    arr[i]=arr[i]+arr[i-1];
                }
                return arr;
                }
            
        
     public static void main(String[] args)
      {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter size");
        int n=sc.nextInt();

         int arr[]= new int[n];
         System.out.println("enter value");
         for( int i=0;i<arr.length;i++)
         {
            arr[i]=sc.nextInt();
         }
         
          int [] pref =prefixarray(arr);
          
      System.out.println("enter query");
      int q= sc.nextInt();
   
          while( q--  > 0)
          {
            System.out.println("enter range");
            int l=sc.nextInt();
            int r=sc.nextInt();
            int ans =pref[r]-pref[l-1];

            System.out.println("sum"+ans);
          }

         
        }
    }
