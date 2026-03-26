import java.util.Scanner;
public class practice1 
{
    static void print(int[]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
    static void swap(int arr[], int i,int j)
    {
    int temp=arr[i];
    arr[i]=arr[j];
    arr[j]=temp;

    }

    static void reverse(int[] arr)
    {
        int n=arr.length;
      
        int i=0,j=n-1;
        while(i<j)
        {
           swap(arr, i, j);

            i++;
            j--;
        }
    }
    static int[] sort(int[]arr)
    {
        int n= arr.length;
        int left=0,right=n-1,k=0;
       
       
       int ans[]=new int [n];
        
        while (left<=right)
        {
            if(arr[left]>arr[right])
            {

            
            ans[k++]= arr[left]*arr[right];
            left++;
            }
       else
     {
        ans[k++]= arr[left]*arr[right];
            right--;
     }
    }

          
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter element");
         int n=sc.nextInt();
         int arr[]= new int [n];
        
            
            System.out.println("enter your element");
            
                for(int i=0;i<arr.length;i++)
                {
                    arr[i]= sc.nextInt();
                }
              
System.out.println("original");
  
                int []ans =sort(arr);
               
                print(ans);
        }
    }

    

