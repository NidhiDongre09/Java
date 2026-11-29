public class hollow 
{
    public static void main(String args[])
    {
        int i,j,n=5;
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=n+1;j++)
            {
                // if((i==n-2||i==n-1)&&(j==n-2||j==n-1||j==n))
                if (i == 1||i == n||j == 1 || j == n+1)
                {
                    System.out.print("*");
                }
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}
