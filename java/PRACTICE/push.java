import java.util.*;
public class push {
    public static void pushatbottam(Stack<Integer> st,int x) 
    {
    if(st.size()==0){
    st.push(x);
    return;
    }
    int top =st.pop();
    pushatbottam(st, x);    
    st.push(top);
    }
    public static void main(String[] args) {
        Stack <Integer>st =new Stack<>();
       
        pushatbottam(st,12);
        System.out.println(st);
    }
}
