

public class suffix {
    


    


    public static void print(int[]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]+" ");
        }
    }
    public static void prefix(int [] arr)
    {
        for(int i=arr.length-2;i>=0;i--){
            arr[i]=arr[i]+arr[i+1];
        }
   
     }
     public static void main(String[] args) {
        int[]arr={1,2,3,4,5};
        prefix(arr);
        print(arr);
     }
    }
