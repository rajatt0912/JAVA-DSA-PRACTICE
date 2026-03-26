
import java.util.Stack;
public class nextsmaller {
  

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
        
        st.push(0);
        ans[0]=-1;
        
        for(int i=1;i<arr.length;i++)
        {
            while(st.size()>0&&arr[st.peek()]>arr[i])
            {
                st.pop();
            }
            if(st.size()==0)
             ans[i]=-1;
             else
            ans[i]=st.peek();
            st.push(i);

        }
        return ans;
    }
    public static void main(String[] args) {
        int [] arr={5,2,4,6,3,5};
      int[]ans =findnextgreater(arr);
      print(ans);

    }
}
