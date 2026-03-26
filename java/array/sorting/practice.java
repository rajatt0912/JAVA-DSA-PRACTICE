public class practice {
    public static void printarray(int [] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]+" ");
        }
    }
    public static void dosort(int [] arr)
    {
        int count =0;
        for(int i=0;i<arr.length;i++)
        {
            for(intj=1;j<arr.length-1;j++)
            {
            if(arr[j]==0&&arr[j+1]!=0)
            {
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
            }  
        }
    }

       
          
       
    public static void main(String[] args) {
        int[]arr={0,5,0,3,4,2};
        dosort(arr);
        printarray(arr);
    }
}
