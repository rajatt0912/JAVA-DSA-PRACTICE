

import java.util.*;
public class palindromestring {
    


   
        static String removeA(String s, int idx)
        {
            if(idx ==s.length())
            {
                return " ";
            }
            String smallans =removeA(s, idx+1);
            return smallans+  s.charAt(idx);
        }
        public static void main(String[] args) {
            Scanner sc =new Scanner(System.in);
            String s = sc.nextLine();
            String z =removeA(s, 0);

            if(z.equals(s))
            {
                System.out.println("palindrome");
            }else{
            System.out.println("not palindrome");
        }
    }
}

