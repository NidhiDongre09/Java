public class permutations {
    public static void permutations(String str,String ans)
    {
        //base case
        if(str.length()==0){
            System.out.println(ans);
            return;
        }
        //recursion
        for(int i=0;i<str.length();i++){
            char cur=str.charAt(i);
            //"abcde"=>"ab"+"de"="abde"
            String Newstr=str.substring(0, i)+ str.substring(i+1);
            permutations(Newstr,ans+cur);
        }
    }
    public static void main(String args[]){
        String str="abc";
        permutations(str,"");

    }
}
