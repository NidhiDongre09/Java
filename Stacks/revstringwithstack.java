import java.util.*;
public class revstringwithstack {
    public static String reversestr(String str){
         Stack<Character> s=new Stack();
         int idx=0;
         while(idx<str.length())
         {
            s.push(str.charAt(idx));
            idx++;
         }
         StringBuilder result=new StringBuilder("");
         while(!s.isEmpty()){
            char curr=s.pop();
            result.append(curr);

         }
         return result.toString();
    }
    public static void main(String[] args) {
        String str="malayalam";
        System.out.println(reversestr(str));
    }

       
}
