import java.util.Stack;

public class minstack {
    static int getmin(int[] arr)
    {
         int p=122122;
        Stack<Integer> st =new Stack<>();
        Stack<Integer> min =new Stack<>();
        for(int i=0;i<arr.length;i++)
        {
                 st.push(arr[i]);
                 if(arr[i]<p)
                 {
                    p=arr[i];
                    min.push(arr[i]);
                 }else{
                    int g=min.peek();
                    min.push(g);
                 }

        }
        return min.peek();
    }
    public static void main(String[] args) {
        int[] arr={7,8,5,1,6,4};
        System.out.println(getmin(arr));
    }
}
