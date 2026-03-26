import java.util.*;
 class findlar
{
    public static int dofinfkd(int[]arr)
    {
        int n=arr.length;
        int k=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>k)
            k=arr[i];
        }
        return k;
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter your size");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
        int k=dofinfkd(arr);
        System.out.println(k);
    }
}
