public class binocoeff {
    public static int factorial(int n)
    {
        int i, f=1;
        for(i=1;i<=n;i++)
        {
            f=f*i;
        }
        return f;
    }
    public static int bincoeff(int n, int r)
    {
        int nfact=factorial(n);
        int rfact=factorial(r);
        int nrfact=factorial(n-r);
        int bincoeff=nfact/(rfact*nrfact);
        return bincoeff;
    }
    public static void main(String args[])
    {
        System.out.println(bincoeff(5, 2));
    }
}
