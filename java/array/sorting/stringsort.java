public class stringsort {
    public static void dosort(String[]frutis)
    {
        for(int i=0;i<frutis.length-1;i++)
        {
            int minidx=i;
            for(int j=i+1;j<frutis.length;j++)
            {
                if(frutis[j].compareTo(frutis[minidx])<0)
                {
                    minidx=j;
                }
            }

                    String temp= frutis[i];
                    frutis[i]=frutis[minidx];
                    frutis[minidx]=temp;
                }
            }
    
    public static void main(String[] args) {
        String[] frutis ={"papaya","lime","watermelon"};
        dosort(frutis);
        for (String val:frutis)
        {
            System.out.println(val);
        }
    }
}