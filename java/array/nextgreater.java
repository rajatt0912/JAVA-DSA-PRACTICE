public class nextgreater {
    static void print(int[]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
        System.out.println(arr[i]+" ");
    }
}
    static int[] dogretarer(int[]arr)
    {
        int []ans=new int[arr.length];
        
        for(int i=0;i<arr.length;i++)
        {
            ans[i]=-1;
            for(int j=i+1;j<arr.length;j++)
            { 
                
                if(arr[i]<arr[j])
                {
                    ans[i] =arr[j];
                    break;
                
                }
                
                

            }
            
        }
        return ans;
    }
    public static void main(String[] args) {
        int [] arr={1,3,2,1,8,6,3,4};
        int[] ans=dogretarer(arr);
        print(ans);
    }
}
