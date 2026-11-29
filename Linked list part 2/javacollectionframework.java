import java.util.LinkedList;
public class javacollectionframework{
    public static void main(String[] args) {
        //create 
        LinkedList<Integer> ll=new LinkedList<>();

        //add
        ll.addLast(1);
        ll.addLast(2);
        ll.addFirst(0);
        System.out.println(ll);
        //0->1->2

        //remove
        ll.removeFirst();
        ll.removeLast();
        System.out.println(ll);
    }
}