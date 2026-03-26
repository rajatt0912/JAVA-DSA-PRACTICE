import java.util.Scanner;

public class sdjkdmn {
    public static void changealpha(String str)
    {
        int n =str.length();
        for(int i=0;i<str.length();i++)
        {
            Char ch = str.charAt(i);
            int asc=(int) ch;
            if(asc>97)
            {
              asc-=32;
              Char dh=(Char) asi;
            }else{}

        }
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter your string");
        String str= sc.nextLine();

        changealpha(str);
    }
}
