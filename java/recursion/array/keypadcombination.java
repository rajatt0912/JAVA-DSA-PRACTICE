

public class keypadcombination {
    static void printss(String s,String currans)
    {
        if(s.length()==0)
        {
            System.out.println(currans);
            return ;
        }
        char curr =s.charAt(0);
        String remString =s.substring(1);
        printss(remString, currans+curr);
        printss(remString, currans);
    }
    public static void main(String[] args) {
        {
            printss("23" ," ");
        }
    }
}

