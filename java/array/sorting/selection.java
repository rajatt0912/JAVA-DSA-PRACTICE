

public class selection {
    public static void dosort(int [] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            int minidx=i;
            for(int j=i+1;j<arr.length;j++)
            {
               if(arr[minidx]>arr[j])
               {
                    minidx=j;
               }
            }
            int temp=arr[i];
            arr[i]=arr[minidx];
            arr[minidx]=temp;
        }
    }
    public static void main(String[] args) {
        int[]arr={7,5,4,1,3,0,1};
        dosort(arr);

        for(int i=0;i<=arr.length-1;i++)
        {
            System.out.println(arr[i]);
        }
    }
    
}
