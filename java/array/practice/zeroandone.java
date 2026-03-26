

public class zeroandone {
    public static void print(int[] arr)
    {
        for(int i=0 ;i<arr.length;i++)
        {
            System.out.println(arr[i]+" ");
        }
    }
    public static void  sort(int[]arr)
    {
        int n=arr.length;
        int l=0;
        int r=n-1;
        while(l<r)
        {
            if(arr[l]==1&&arr[r]==0)
            {
                int temp =arr[l];
                arr[l]=arr[r];
                arr[r]=temp;

                l++;
                r--;
            }
            if(arr[l]==0)
            l++;
            if(arr[r]==1)
            r--;

        }

    print(arr);
    }
    public static void main(String[]args)
    {
          int[] arr={0,1,0,1,1,0};
          sort(arr);
    }


}
