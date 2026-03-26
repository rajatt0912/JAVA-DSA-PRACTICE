import java.util.*;
public class practiceunique {
    public static void display(int[]arr)
{
    for(int i=0;i<arr.length;i++)
    {
        System.out.println(arr[i]);
    }
}    
public static void findunique(int[]arr)
{
    for(int i=0;i<arr.length;i++)
    {
        for(int j=i+1;j<arr.length;j++)
        {
            if(arr[i]==arr[j])
            {
                arr[i]=-1;
                arr[j]=-1;
            }
        }
    }
    int t=-1;
    if(arr[i]>0)
    {
        t=arr[i];
    }
} 
public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.println("enter your size");
    int n=sc.nextInt();
    System.out.println("enter your value");
    for(int i=0;i<n;i++)
    {
         arr[i]=sc.nextInt();
    }
    findunique(arr);
    display(arr);
}
}
