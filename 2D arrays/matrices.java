import java.util.*;
public class matrices{
    public static boolean search(int matrix[][],int key)
    {
        int  max=Integer.MIN_VALUE,min=Integer.MAX_VALUE,n=matrix.length,m=matrix[0].length;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(matrix[i][j]==key)
                {
                    System.out.println("the element"+key+" found at cell ["+i+","+j+"]");
                    return true;
                }
            }
        }
        System.out.println("key not found");
        return false;
    }
     public static void maxmin(int matrix[][])
     {
         int max=Integer.MIN_VALUE, min=Integer.MAX_VALUE,n=matrix.length,m=matrix[0].length;
         for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(matrix[i][j]>max)
                {
                    max=matrix[i][j];
                }
                if(matrix[i][j]<min)
                {
                    min=matrix[i][j];
                }
            
            }
        }
        System.out.println("Maximum elemet is:"+max);
        System.out.println("Minimum elemet is:"+min);

     }
    public static void main(String[] args) {
        int key=3,matrix[][]=new int[3][3];
        int n=matrix.length,m=matrix[0].length;
        System.out.println("Enter a 3x3 matrix:");
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                matrix[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                System.out.print(matrix[i][j]+"  ");
            }
            System.out.println();
        }

        search(matrix,key);

        maxmin(matrix);
        
    }
}