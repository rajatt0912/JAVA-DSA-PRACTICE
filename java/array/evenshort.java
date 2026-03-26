import java.util.*;
 public class evenshort
 {
    static void print(int[]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
       System.out.println();
    }
    static void swap(int [] arr,int i ,int j)
    {
        int temp =arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    static void evensort(int []arr)
    {
        int n=arr.length;
        int i=0;
        int j=n-1;
        while(i<j)
        {
            if(arr[i]%2==1 && arr[j]%2==0)
            {
                swap(arr, i, j);
                i++;
                j--;
            }
            if(arr[i]%2==0)
            {
                i++;
            }
            if(arr[j]%2==1)
            {
                j--;
            }
    
        }
     }
     public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter size");
        int n=sc.nextInt();
        int arr[] =new int[n];
        System.out.println("enter number");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("original array");
        print(arr);

        evensort(arr);

        System.out.println("after sort");
        print(arr);
        
     }
    }






     