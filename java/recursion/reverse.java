

import java.util.*;
public class reverse {
    


   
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
            System.out.println(removeA(s, 0));
        }
    }