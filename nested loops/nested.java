public class nested{
    public static void main(String args[])
    {
        //PYRAMID
        int i,j;
        for(i=0;i<4;i++)
        {
            for(j=0;j<=i;j++)
            {
                System.out.print("*\t");
            }
            System.out.println();
        }

        //INVERTED PYRAMID
      
        for(i=1;i<=4;i++)
        {
            for(j=1;j<=4-i+1;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

        //HALF PYRAMID PATTERN
        for(i=1;i<=10;i++)
        {
            for(j=1;j<=i;j++)
            {
                System.out.print(j);
            }
            System.out.println();
        }
        //CHARACTER PATTERN
        int n=7;
        char ch='A';
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=i;j++)
            {
                System.out.print(ch);
                ch++;
            }

            System.out.println();
        }
    }
}