import java.util.Stack;

public class nextgreater
 {
    static void print(int[]arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]+" ");
        }
    }
    static int[] findnextgreater(int[]arr)
    {
        int n=arr.length;
        int [] ans=new int[n];
        Stack<Integer> st= new Stack<>();
        
        st.push(arr[n-1]);
        ans[n-1]=-1;
        
        for(int i=n-2;i>=0;i--)
        {
            while(st.size()>0&&st.peek()<=arr[i])
            {
                st.pop();
            }
            if(st.size()==0)
             ans[i]=-1;
             else
            ans[i]=st.peek();
            st.push(arr[i]);

        }
        return ans;
    }
    public static void main(String[] args) {
        int [] arr={1,3,5,1,8,6,9,4};
      int[]ans =findnextgreater(arr);
      print(ans);

    }
}
