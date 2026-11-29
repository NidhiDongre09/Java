import java.util.*;
public class odeven {
    public static void oddeven(int n)
    {
        int bitMask=1;
        if((n & bitMask)==0)
        {
            System.out.println("The number is even");
        }
        else
        {
            System.out.println("The number is odd");
        }
    }
    public static int getIthbit(int n,int i)
    {
        int bitmask=1;
        if((n&(bitmask<<i))==0)
            return 0;
        else
            return 1;
    
    }
    public static int setIthbit(int n,int i)
    {
        int bitmask=1<<i;
        return n|bitmask;
    }
    public static int clearIthbit(int n,int i)
    {
        int bitmask=1<<i;
        return n&~(bitmask);
    }
    public static int updateIthbit(int n,int i,int newbit)
    {
    //     if(newbit==1){
    //         return clearIthbit(n,i);
    //     }
    //     else{
    //         return setIthbit(n,i);
    //     }
       n=clearIthbit(n,i); 
       int bitmask=newbit<<i;
       return n|bitmask;
    }
    public static int clearlastIthbit(int n,int i)
    {
        int bitmask=(-1)<<i;//or ~0<<i;
        return n&bitmask;

    }
    public static int clearrangeofithbit(int n,int i,int j)
    {
            int a=(~0)<<(j+1);
            int b=(1<<i)-1;
            int bitmask=a|b;
            return bitmask & n;
    }
    public static boolean ispowerof2(int n)
    {
        if((n&(n-1))==0)
        {
            return true;
        }
        else{
            return false;
        }
    }

    public static void main(String[] args) {
        //  System.out.print("Enter a number:");
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // oddeven(n);
        // System.out.println(getIthbit(10,2));
        // System.out.println(setIthbit(10,2));
        // System.out.println(clearIthbit(10,1));
        // System.out.println(updateIthbit(10,2,1));
        System.out.println(clearlastIthbit(15,3));
        // System.out.println(clearrangeofithbit(10,2,4));
        // System.out.println(ispowerof2(10));

    }
}
