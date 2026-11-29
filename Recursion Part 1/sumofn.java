import java.util.*;
public class sumofn {
    public static int sum(int n)
    {
        
        if(n==1)
        {
            return 1;
        }
        return n+sum(n-1);
    }



    public static void main(String args[])
    {
        System.out.println("Enter the valueof n:");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sum(n);
        System.out.println(sum(n));

    }
}
