

import java.util.Scanner;

public class reverse {
       static String reversestring (String p,int idx)
       {
        if(idx==p.length())
        {
            return " ";
        }
         String srr =reversestring(p,idx+1);
           return srr+p.charAt(idx);
       }
       public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter your string");
        String p=sc.nextLine();
        System.out.println(reversestring(p, 0));
       }
    
}
