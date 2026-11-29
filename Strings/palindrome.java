public class palindrome {
    public static Boolean check(String str) {
        str=str.toLowerCase();
        int n = str.length();
        for(int i=0;i<n/2;i++)
        {
            if(str.charAt(i)!=str.charAt(n-i-1))
            {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String str="A man a plan a canal Panama"; 
        System.out.println(check(str));
       
    }
}
