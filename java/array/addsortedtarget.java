import java.util.*;
public class addsortedtarget
 {
    static void findsortedtarget(int arr[],int target)
    {
        int left=0;
        int right=arr.length-1;
        for(int i=0;i<arr.length;i++)
        {
            
            while(left<right)
            {
                int sum=arr[left]+arr[right];
                if(sum==target)
                {
                    System.out.println("taget find");
                    return;
                }
                if(sum<target)
                {
                    left++;
                }else{
                    right--;
                }

            }
        }
        System.out.println("not found ");
    }
    public static void main(String[] args) {
        int[]arr={2,7,11,15};
       findsortedtarget(arr, 9);
    }
    
}
