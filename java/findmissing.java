public class findmissing {
    public static int findhfg(int[]arr,int n)
    {
        int sum=(n*(n+1))/2;
        int k=0;
        for(int i=0;i<arr.length;i++)
        {
            k=k+arr[i];
        }
        return sum-k;
    }
    public static void main(String[] args) {
        int []arr={1,2,3,5,6,7};
        int n=7;
        System.out.println(findhfg(arr, n));
    }
}
