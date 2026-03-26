class arrays{
    void showarray()
    {
        
        int ages[][] =new int[3][4];
        String name[]= new String[1];
        ages[0][1]=4;
        ages[1][1]=6;
        ages[2][1]=8;
         
        name[0]="rajat";
        System.out.println(ages[0][1]);
      

    }
}
public class main4 {
    public static void main(String[] args) {
        arrays obj = new arrays();
        obj.showarray();
    }
    
}
