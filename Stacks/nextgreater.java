import java.util.*;
public class nextgreater {
    public static void main(String[] args) {
        int arr[]={6,8,0,1,3};
        Stack<Integer> s=new Stack<>();
        int nxtgreater[]=new int[arr.length];
        for(int i=0;i<=arr.length-1;i++)
        {
            while(!s.isEmpty()&&arr[s.peek()]<=arr[i])
                s.pop();
            if(s.isEmpty())
                nxtgreater[i]=-1;
            else
                nxtgreater[i]=arr[s.peek()];
            s.push(i);
        }
        for(int i=0;i<nxtgreater.length;i++)
        {
            System.out.print(nxtgreater[i]+" ");
        }
        System.out.println();

        //next greater right  for(i=arr.length) while(s.peek<=arr[i])
        //next greater left   for(i=0) while(s.peek<=arr[i])
        //next smaller right for(i=arr.length) while(s.peek>=arr[i])
        //next smaller left  for(i=0) while(s.peek>=arr[i])
    }
}
