

public class oddeven {
    public static void sort(int[]arr)
    {
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]%2==0)
            {
                count++;
            }
        }
        
        for(int i=0;i<count;i++)
        {

        }
        
    }
    public static void main(String[] args) {
        int[] arr={2,1,5,3,6,8};
        sort(arr);
    }
    
}
