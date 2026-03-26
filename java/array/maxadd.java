public class maxadd {
    public static void print(int []ans)
    {
        for (int i=0;i<ans.length;i++)
        {
        System.out.println(ans[i]+" ");
    }
}
    public static int[] dodo(int[]arr)
    {
        int []ans=new int[arr.length];
        for(int i=0;i<arr.length;i++)
        {
            int max=i;
            
            for(int j=0;j<=i;j++)
            {c 
                if(arr[j]>=arr[max])
                {
                   max=j;


                   
                }
             
              
            }
            ans[i]=arr[i]+arr[max];
          
           
        }
        return ans;
        
    }
    public static void main(String[] args) {
        int []arr ={1,3,4,2,6};
       int []ans=dodo(arr);
       print(ans);
       
    }
}
