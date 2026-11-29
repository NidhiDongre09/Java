public class binarystrings {
    public static void binarystrings(int n,int lastplace,String str){
        //badse case
        if(n==0){
            System.out.println(str);
            return;
        }
        
        //kaam
        // if(lastplace==0){
        //    binarystrings(n-1,0,str.append("0"));
        //    binarystrings(n-1,1,str.append("1"));
        // }
        // else
        //      binarystrings(n-1,0,str.append("0"));

        //no consecutive ones
        binarystrings(n-1,0,str+"0");
        if(lastplace==0)
        {
            binarystrings(n-1,1,str+"1");
        }

          //no consecutive zeros
        // binarystrings(n-1,1,str+"1");
        // if(lastplace==1)
        // {
        //     binarystrings(n-1,0,str+"0");
        // }


    }
    public static void main(String[] args) {
        binarystrings(3,0,"");
        
    }
}
