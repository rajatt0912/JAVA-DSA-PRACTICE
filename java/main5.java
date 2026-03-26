class arrays{
    void showarray()
    {
        
        int ages[] =new int[3];
        String name[]= new String[1];
        ages[0]=4;
        ages[1]=6;
        ages[2]=8;
         
        name[0]="rajat";
        System.out.println(ages[0]);
        System.out.println(name[0]);
        System.out.println(ages.length);

    }
}
public class main5 {
    public static void main(String[] args) {
        arrays obj = new arrays();
        obj.showarray();
    }
    
}
