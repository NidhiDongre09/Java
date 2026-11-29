import java.util.*;

public class JAVACOLLframework {
    public static void main(String[] args) {
        // Queue q = new Queue(5);
        // Queue<Integer> q = new LinkedList<>();//or ArrayDeque  ///queue cannot have its obj coz its an interface
        Queue<Integer> q = new ArrayDeque<>();//or ArrayDeque  ///queue cannot have its obj coz its an interface

        q.add(1);
        q.add(2);
        q.add(3);
        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}



//Time complexity is O(1)
