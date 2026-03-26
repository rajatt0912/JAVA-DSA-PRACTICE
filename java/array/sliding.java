public class sliding {
    static int findgreatest(int[]arr,int k)
    {
           int n=arr.length;
           int sum=0;
           for(int i=0;i<k;i++)
           {
            sum+=arr[i];
           }
           for(int i=k;i<n;i++)
           {
                   sum+arr[k]-arr[i]
           }
    }
    public static void main(String[] args) {
        int []arr={2,4,6,7,5,1,2};
        int k=3;
       System.out.println(findgreatest(arr, k));
    }
}
