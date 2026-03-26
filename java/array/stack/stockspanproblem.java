import java.util.*;
public class stockspanproblem {
    

    
    static void print(int[] arr) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    static int[] calculateSpan(int[] prices) {
        int n = prices.length;
        int[] span = new int[n];
        Stack<Integer> st = new Stack<>(); 

        for (int i = 0; i < n; i++) {
           
            while (!st.isEmpty() && prices[st.peek()] <= prices[i]) {
                st.pop();
            }

          
         

            if (st.size()==0) {
                span[i] =  1;
            } else {
                span[i] = i - st.peek();
            }
            
       
            st.push(i);
        }

        return span;
    }

    public static void main(String[] args) {
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        int[] span = calculateSpan(prices);
        print(span);
    }
}

