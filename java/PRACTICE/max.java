import java.util.*;

 public class max
{
      static int findmax(int []arr)
   {
           int min=0;
           for(int i=0;i<arr.length;i++)
           {
            if(arr[i]>min)
            {
                min=arr[i];
            }
           } 
               return min; 
   }



   public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    System.out.println("enter your size");
    int x=sc.nextInt();
    int [] arr =new int[x];
    System.out.println("enter your number");
   for(int i=0;i<arr.length;i++)
   {
    arr[i]=sc.nextInt();
   }
     System.out.println(findmax(arr))5;
   }
}

    

