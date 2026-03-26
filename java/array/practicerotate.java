import java.util.*;
public class practicerotate {
    public static void printarray(int[]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
    public static void swapp(int[]arr,int i,int j)
    {
        while(i<j)
        {
            int temp =arr[i];
            arr[i]=arr[j];
            arr[j]=temp;

            i++;
            j--;
        }
        
    }
    public void reverse(int [] arr)
    {
        int n=arr.length;
        swapp(arr,n-k-1,n);
        swapp(arr, 0, n-k);
        swapp(arr, 0, n-1);
    }
    
}
