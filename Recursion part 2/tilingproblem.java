public class tilingproblem {
    public static int tiling(int n)
    {
        if(n==1||n==0)
        {
            return 1;
        }
        //vertical choice
        int fn1=tiling(n-1);

        //horizonrtal choice
        int fn2=tiling(n-2);

        int totalways=fn1+fn2;
        return totalways;
    }
    public static void main(String[] args) {
        System.out.println(tiling(4));
    }
}
