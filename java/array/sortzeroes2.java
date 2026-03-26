import java.util.*;
public class sortzeroes2 {
     static void print(int []arr)
        {
            for(int i=0;i<arr.length;i++)
            {
                System.out.println( arr[i]);
            }
        }
        static void swap(int[] arr,int start ,int last)
        {
            int temp = arr[start];
            arr[start]=arr[last];
            arr[last]=temp;
        }
       static void dosort(int [] arr)
        {
            int n=arr.length;
            int start=0;
            int last =n-1;
            while(start<last)
            {
                if(arr[start]==1 && arr[last]==0)
                {
                    swap(arr, start, last);
                    start++;
                    last--;
                }
                if(arr[start]==0)
                {
                    start++;
                }
                if(arr[last]==1)
                {
                    last--;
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
             System.out.println("sorted");
             print(arr);
        
    }
    }



    