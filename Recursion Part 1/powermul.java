public class powermul {
    // public static int power(int x,int n){
    //     if(n==0)
    //     {
    //         return 1;
    //     }
    //     return x*power(x,n-1);


    // }

    //optimised code
    public static int power(int a,int n){
        
        if(n==0)
        {
            return 1;
        }
        int halfpow=power(a,n/2);
        int halfpowsq=halfpow*halfpow;
        if(n%2!=0)
        {
           return a*halfpowsq;
        }
        
        return  halfpowsq;

    }


    public static void main(String[] args) {
        System.out.println(power(2,-2));
        
    }
    
}
