import java.util.*;
public class evenodd
{
    public static void main(String args[])
    {
        int[] a=new int[11];
        int i,j,evensum=0,oddsum=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 10 numbers:");
        for(i=1;i<=10;i++)
        {
            a[i]=sc.nextInt();
        }
        for(i=1;i<=10;i++)
        {
            if(a[i]%2==0)
            {
                evensum=evensum+a[i];
            }
            else
            {
                oddsum=oddsum+a[i];
            }
        }
        System.out.println("The sum of even integers is: "+evensum);
        System.out.println("The sum of odd integers is: "+oddsum);
    }
        
}