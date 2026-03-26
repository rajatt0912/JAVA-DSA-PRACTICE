public class reverse1 {



    static void printarray(int arr[])
    {
      for(int i=0;i<arr.length;i++)
      {
          System.out.println(arr[i]);
      }
    }

  static int[] reverse(int []arr)
  {
    int j=0;
    int ans[]= new int[arr.length];
    for(int i=(arr.length-1);i>=0;i--)
    {
        ans[j++]=arr[i];
        
    }
  
    return ans;
  } 
 

  public static void main(String[] args) {
    int arr[]={1,2,3,4};
    int ans[]= reverse(arr);
    printarray(ans);
   
  }
    
}
