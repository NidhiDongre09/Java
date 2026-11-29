import java.util.*;

public class interleave {
    public static void interLeaves(Queue<Integer> q) {
        Queue<Integer> firhalf = new LinkedList<>();
        int size = q.size();
        for (int i = 1; i <= size/2; i++) {
            firhalf.add(q.remove());
        }
        while (!firhalf.isEmpty()) {
            q.add(firhalf.remove());
            q.add(q.remove());
        }
    }
    public static void main(String args[]) {
        Queue<Integer> q = new LinkedList<>();
        for (int i = 1; i <= 7; i++) {
            q.add(i);
        }
        System.out.println(q);
        interLeaves(q);
        // while (!q.isEmpty()) {
        //     System.out.print(q.remove() + " ");
        // }
        System.out.println(q);
    }
}
