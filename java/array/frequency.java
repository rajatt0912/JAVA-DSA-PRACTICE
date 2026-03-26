import java.util.*;
public class frequency {

    static int [] dofrequency(int[] arr)
    {
        int [] freq=new int[100005];
        for(int i=0;i<arr.length;i++)
        {
            freq[arr[i]]++;
        }
        return freq;
    }

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter size");
        int n=sc.nextInt();
        int arr[] =new int[n];
        System.out.println("enter number");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
        int[]freq= dofrequency(arr);

        System.out.println("enter query");
        int q=sc.nextInt();
        while(q>0)
        {
            System.out.println("enter search");
            int v=sc.nextInt();
            if(freq[v]>0)
            {
                System.out.println("yes");
            }
            else{
                System.out.println("no");
            }
            q--;
        }
    }
    
}
