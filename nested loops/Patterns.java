public class Patterns {
    public static void hollow_rec(int r,int c)
    {
        int i,j;
        for(i=1;i<=r;i++)
        {
            for(j=1;j<=c;j++)
            {
                if(i==1||i==r||j==1||j==c)
                {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void inv_rot_half_pyra(int n)
    {
        int i,j;        
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=n-i;j++)
            {
                System.out.print(" ");
            }
            for(j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void inv_half_num_pyra(int n)
    {
        int i,j;
         for(i=1;i<=n;i++)
        {
            for(j=1;j<=n-i+1;j++)
            {
                System.out.print(j+" ");
                
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void floyds_tri(int n)
    {
        int num=1,i,j;
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=i;j++)
            {
                System.out.print(num+"\t");
                num++;
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void zero_one_triangle(int n)
    {
        int i,j;
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=i;j++)
            {
                if((i+j)%2==0)
                    System.out.print("1");
                else{
                    System.out.print("0");
                }
            }
            System.out.println();
        }
    }
    public static void butterfly_pattern(int n)
    {
        int i,j;
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            for(j=1;j<=2*(n-i);j++)
            {
                System.out.print(" ");
            }
            for(j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        for(i=n;i>=1;i--)
        {
           for(j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            for(j=1;j<=2*(n-i);j++)
            {
                System.out.print(" ");
            }
            for(j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void solid_rhombus(int n)
    {
        int i,j;
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=n-i;j++)
            {
                System.out.print(" ");
            }
            for(j=1;j<=n;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
     public static void hollow_rhombus(int n)
     {
        int i,j;
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=n-i;j++)
            {
                System.out.print(" ");
            }
            for(j=1;j<=n;j++)
            {
                if(i==1||i==n||j==1||j==n)
                    System.out.print("*");
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();

        }
        public static void diamond(int n)
        {
            int i,j;
            for(i=1;i<=n;i++)
            {
                for(j=1;j<=i-i;j++)
                    System.out.print(" ");
                for(j=1;j<=n;j++)
                    System.out.print("*");
            }
            System.out.println();
        }
     }
    public static void main(String args[])
    {
    //     hollow_rec(7,10);
    //     inv_rot_half_pyra(10);
    //     inv_half_num_pyra(5);
    //     floyds_tri(4);
    //     zero_one_triangle(10);
        // butterfly_pattern(4);
        // solid_rhombus(5);
            // hollow_rhombus(5);
            diamond(4);
    }
}
