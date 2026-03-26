 import java.util.*;
 public class subarray {
    
    public static int countSubarray(int n,int[] arr) {
        HashMap<Integer,Integer> prefixcount = new HashMap<>();
        int prefixsum=arr[0];
        int count =0;
        for(int i=1;i<arr.length;i++)
        {
            prefixsum +=arr[i];
        }
           if(prefixcount.containsKey(prefixsum-1))
           {
            count=map.get(prefixsum-1);
           }
        
    }
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
      
        int[] arr = new int[n];
        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(countSubarray(n, arr));
    }
}




    