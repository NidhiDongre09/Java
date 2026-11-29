
import java.util.*;
public class mul 
{
    public static void main(String args[])
    {
        int i,n,mul;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        n=sc.nextInt();
        for(i=1;i<=10;i++)
        {
            mul=n*i;
            System.out.println(n+"*"+i+"="+mul);
        }
    }
}

