public class insertionsort {
    
    public static void  dosort(int[]arr) {
        {
           for(int i=1;i<arr.length;i++)
           {
            int j=i;
            while(j>0&&arr[j-1]>arr[j])
            {
                int temp=arr[j];
                arr[j]=arr[j-1];
                arr[j-1]=temp;
                j--;
            }
           }
        }
    }
    public static void main(String[] args) {
        int[] arr={2,4,5,7,3,9};
        dosort(arr);
        for(int val:arr)
        {
            System.out.print(val+" ");
        }
    }
}
