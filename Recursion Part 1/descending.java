import java.util.*;
public class descending{
    public static int desorder(int num)
    {
        if(num==1)
        {
            return 1;
        }
        System.out.print(num+" ");
        return desorder(num-1);
    }

    public static void incorder(int num)
    {
        if(num==1)
        {
            System.out.print(num+" ");
            return;
        }
        incorder(num-1);
        System.out.print(num+" ");
    }
    public static int fact(int num)
    {
        if(num==0)
        {
            return 1;
        }
        return num*fact(num-1); 
    }
    
    
    public static void main(String[] args) {
        // int n=1;
        System.out.print("Enter the value of num:");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        // System.out.println(fact(num));
        System.out.println(desorder(num));
        // incorder(num);
        // System.out.println(incorder(num));
        
    }
}