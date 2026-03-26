public class mergesort {
    public static void print(int[]arr)
    {
        System.out.println(arr[i]+" ");
    }
    
    public static void dosort(int[]arr,int l,int r)
    {

        if(l==r)
        {
            return;
        }

        int mid=(l+r)/2;
        dosort(arr, l, mid);
        dosort(arr, mid+1, r);

        
    }
 public static void mergesort(int[]arr)
 {
       int n1=mid-l+1;
       int n2=r-mid;
 }
