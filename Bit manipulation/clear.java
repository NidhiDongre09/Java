public class clear {
     public static int clearrangeofithbit(int n,int i,int j)
    {
            int a=(~0)<<(j+1);
            int b=(1<<i)-1;
            int bitmask=a|b;
            return bitmask & n;
            
    }
    public static void main(String[] args) {
        System.out.println(clearrangeofithbit(10,2,4));
    
    }
}
