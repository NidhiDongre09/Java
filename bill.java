import java.util.*;
public class bill 
{
    public static void main(String args[])
    {
        float total;
        Scanner sc=new Scanner(System.in);
        float pencil=sc.nextFloat();
        float pen=sc.nextFloat();
        float eraser=sc.nextFloat();
        total=(pencil+pen+eraser)+((pencil+pen+eraser)*(0.18f));
        System.out.println("The total is:"+total);
        // Float newTotal=total + (0.18f*total);
        // System.out.println("The total with 18% tax is:"+newTotal);
        
    }
}
