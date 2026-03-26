
import java.util.*;
public class largets {
    public  static void doreverse(int[] arr)
    {
         swap(arr);
         
        for(int i=0;i<arr.length;i++)
          {
        System.out.print(arr[i]);
          }
    }
       
      public  static void swap(int[]arr)
       {
        int n=arr.length;
        int i=0;
        int j=n-1;
         while(i<j)
         {
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;

            i++;
            j--;
         }
       
    }
    public static void main(String[] args) {
      int[] arr={1,2,3,4};
     
      doreverse(arr);
    }
}
