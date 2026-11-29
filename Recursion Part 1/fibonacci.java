public class fibonacci {
    public static int fibo(int n)
    {
        if(n==0)
        {
            return 0;
        }
        if(n==1)
        {
            return 1;
        }
        return fibo(n-1)+fibo(n-2);
    }
    


    public static void main(String[] args) {
        int n=25;
        System.out.println(fibo(n));
    }
}


//tc: O(2^n)
