public class fact 
{
    public static void main (String[] args)
    {
        // int fact;
        // fact=factorial(7);
        System.out.println(factorial(3));
    }
    
    public static int factorial(int n)
    {
        int i, f=1;
        for(i=1;i<=n;i++)
        {
            f=f*i;
        }
        return f;
    }
}
