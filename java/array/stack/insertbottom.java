import java.util.Stack;

public class insertbottom {
    public static void main(String[] args) {
        Stack<Integer> st =new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
       
        Stack<Integer> gt =new Stack<>();
        int x=8;
        while(st.size()>0)
        {
            gt.push(st.pop());
        }
          st.push(8);
          while (gt.size()>0) 
          {
          st.push(gt.pop());
          }
          System.out.println(st);
    }
}
