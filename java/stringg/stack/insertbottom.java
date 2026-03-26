import java.util.*;
public class insertbottom {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(4);
        st.push(7);
        st.push(9);
        st.push(3);
        st.push(2);
        System.out.println(st);
        int idx=2;
        int x=6;
        Stack<Integer> temp = new Stack<>();
       while(st.size()>idx)
       {
        temp.push(st.pop());

       }
       st.push(x);
       while(temp.size()>0)
       {
     
        st.push(temp.pop());

       }
      System.out.println(st);

     
    }
    
}
