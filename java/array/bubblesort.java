import java.util.*;
public class bubblesort {
    public static void display(int[]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+ " ");
        }
    }
    public static void bubblesort(int[]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]>arr[j])
                {
                    int temp =arr[i];
                    arr[i]= arr[j];
                    arr[j]=temp;
                }
            }
        }
      
    }
    public static void main(String[] args) {
        int[] arr = {1,2,5,3,7,0,3};
        bubblesort(arr);
        display(arr);
        
    }
    
}
