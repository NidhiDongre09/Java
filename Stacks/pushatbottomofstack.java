import java.util.*;
public class pushatbottomofstack {
    public static void pushatbottom(Stack<Integer> s,int ele){
        if(s.isEmpty())
        {
            s.push(ele);
            return;
        }
        int top=s.pop();
        pushatbottom(s,ele);
        s.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> s=new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        pushatbottom(s,0);
        while(!s.isEmpty()){
            System.out.println(s.pop());
        }
    }
}
