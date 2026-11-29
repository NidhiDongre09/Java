public class clear {
     public static int clearrangeofithbit(int n,int i,int j)
    {
            int a=(~0)<<(j+1);
            int b=(1<<i)-1;
            int bitmask=a|b;
            return bitmask & n;
            
    }
     public static boolean ispowerof2(int n)
    {
        return ((n&(n-1))==0);
        
    }
    public static int countsetbits(int n)
    {
        int count=0;
        while(n>0){
            if((n&1)!=0)
                count++;
            n=n>>1;
        }
        return count;
    }
    public static int fastexpo(int a,int n)
    {
       int ans=1; 
       while(n>0)
       {
            if((n&1)!=0){//check LSB
                ans=ans*a;
            }
            a=a*a;
            n=n>>1;
       }
       return ans;
    }
    
    public static void main(String[] args) {
        System.out.println(clearrangeofithbit(10,2,4));
        System.out.println(ispowerof2(8));
        System.out.println(countsetbits(15));
        System.out.println(fastexpo(7,3));

    
    }
}
