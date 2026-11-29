import java.util.Scanner;

public class factorial 
{
    public static void main(String args[])
    {
        int i,fact=1,n,mul;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        n=sc.nextInt();
        if(n<0)
        {
            System.out.println("Enter a positive number!!");
        }
        else if(n==0||n==1)
        {
            System.out.println("Factorial is 1");
        }
        else
        {
            for(i=1;i<=n;i++)
            {
                fact=fact*i;
            }
            System.out.println("The factorial of "+n+" is "+fact);
        }
    }
}
