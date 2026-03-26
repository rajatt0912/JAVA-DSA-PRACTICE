import java.util.Scanner;
public class prefix {
      static void printarray(int arr[],int l,int r)
        {
          for(int i=0;i<arr.length;i++)
          {
              System.out.println(arr[i]);
          }
        }
          
            
             static int[] prefixarray(int[] arr) {
              int[]pref=new int[r];
              pref[0]=arr[0];
              for(int i=1;i<arr.length-1;i++)
              {
                pref[i]=arr[i]+pref[i-1];
              }
              return pref;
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
         
         int[] pref=prefixarray(arr,0,3);
      System.out.println("result");
      printarray(pref);
         
        }
    }
