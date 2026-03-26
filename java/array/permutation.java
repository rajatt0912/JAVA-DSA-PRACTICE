import java.util.ArrayList;
import java.util.List;

public class permutation {

public static void printe(String str, String t, List<String>l)
{
if(str.equals(""))
{
       l.add(t);
        return;
}
for(int i=0;i<str.length();i++)
 {
     char ch = str.charAt(i); // b
     String left = str.substring(0, i); // a
     String right = str.substring(i + 1); // c
     String rem =left + right;

     printe(rem, t + ch, l);
}
}
public static void main(String[] args) {
    int count =0;
    String str= "abcd";
    List<String> l =new ArrayList<>();
    printe(str, "", l);
    for(int i=0;i<l.size();i++)
    {
        System.out.println(l.get(i));
        System.out.println(count++);
    }
    }
}