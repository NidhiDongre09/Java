import java.util.*;
public class operations{
    public static void swap(ArrayList<Integer> list,int idx1,int idx2){
        int  temp=list.get(idx1);
        list.set(idx1,list.get(idx2));
        list.set(idx2,temp);

    }
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();

        list.add(2);
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(6);
        System.out.println(list);

        

        // System.out.println(list);

        // list.add(1,9);
        // System.out.println(list);

        // //getopeartion
        // int ele=list.get(2);
        // System.out.println(ele);

        // //delete
        // list.remove(3);
        // System.out.println(list);

        // //set 
        // list.set(2,10);
        // System.out.println(list);

        // //contains
        // System.out.println(list.contains(1));
        // System.out.println(list.contains(14));

        // System.out.println(list.size());
        
        // for(int i=0;i<list.size();i++)
        // {
        //     System.out.print(list.get(i)+" ");
        // }
        // System.out.println();

        // //print reverse of array list - O(n)
        // for(int i=list.size()-1;i>=0;i--)
        // {
        //     System.out.print(list.get(i)+" ");
        // }

        //max of array list-O(n)
    //     int max=Integer.MIN_VALUE;
    //    for(int i=0;i<list.size();i++)
    //    {
            
    //         int k=list.get(i);
    //         // if(k>max){
    //         //     max=k;
    //         // }
    //         max=Math.max(max,k);
            
    //    }
    //    System.out.println("max element:"+max);

       //swap two numbers
       swap(list,1,3);
       System.out.println(list);
    }
}