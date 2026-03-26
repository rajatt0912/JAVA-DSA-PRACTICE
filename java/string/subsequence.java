
import java.util.*;

public class subsequence {
    static void findsubsequence (String s ,int idx)
    {
    
    if(idx=s.length())
    {
        return ans;
    }
     smallans =findsubsequence(s, idx+1);
    return smallans;
  
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("enter your string");
        String s=sc.nextLine();

        System.out.println(findsubsequence(s,0));

    }
    
}
