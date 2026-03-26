import java.util.*;
public class square {
    static void print(int []arr)
        {
            for(int i=0;i<arr.length;i++)
            {
                System.out.println( arr[i]);
            }
        }
        static void swap(int[] arr,int i ,int j)
        {
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
        static void reverse(int [] arr)
        {
            int n=arr.length;
            int i=0,j=n-1;
            while (i<j)
            {
                swap(arr, i, j);
                i++;
                j--;
            }
        }
       static int[] dosort(int [] arr)
        {
            
        
        int n=arr.length;
        int i=0,j=n-1,k=0;
        int ans[] =new int[n];
         while(i<=j)
         {
            if(Math.abs(arr[i])>Math.abs(arr[j]))
            {
               ans[k++]=arr[i]*arr[i];
               i++;
            
            }
            else{
                ans[k++]=arr[j]*arr[j];
                j--;
            }
         }
         reverse(ans);
         return ans;
        
           
         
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
            System.out.println("original array");
            print(arr);

            int [] ans=dosort(arr);
            

            
            print(ans);
        
    }
    }
