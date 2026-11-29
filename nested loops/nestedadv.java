public class nestedadv {
    public static void main(String args[])
    {
        int i,j,n=4;
        int num=1;
        // INVERTED AND ROTATED HALF PYRAMID
        // my code
        for(i=1;i<=n;i++)
        {
            
            for(j=1;j<=n-i;j++)
            {
                System.out.print(" ");
            }
            for(j=i-1;j>=1;j--)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        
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

        //FLOYD TRIANGLE PATTERN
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
        //INVERTD HALF PYRAMID WITH NUMBERS PATTERN
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=n-i+1;j++)
            {
                System.out.print(j+"\t");
                
            }
            System.out.println();
        }
        System.out.println();

        //HOLLOW RECTANGLE PATTERN
        
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=n+1;j++)
            {
                // if((i==n-2||i==n-1)&&(j==n-2||j==n-1||j==n))
                // {
                //     System.out.print(" ");
                // }
                // else
                //     System.out.print("*");
                if(i==1||i==4||j==1||j==5)
                    System.out.print("*");
                else    
                    System.out.print(" ");
            }
            System.out.println();
        }   
        System.out.println();         
        // 0-1 triangle pattern
        for(i=0;i<n;i++)
        {
            for(j=0;j<=i;j++)
            {
                // if
                    System.out.print("0");
                // else
                    System.out.print("1");
            }
            System.out.println();
        }
      
    }
}

