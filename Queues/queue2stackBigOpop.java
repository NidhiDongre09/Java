import java.util.*;

public class queue2stackBigOpop {
    static class Queue {
        static Stack<Integer> s1=new Stack<>();
        static Stack<Integer> s2=new Stack<>();

        public boolean isEmpty() {
            return s1.isEmpty();
        } 
        public void enqueue(int data) {
            s1.push(data);
        }
        

        public int dequeue() {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
            if (s2.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            int ele = s2.pop();
            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }

            
            return ele;
        }

        public int peek(){
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
            if (s2.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            int ele = s2.peek();
            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }

            
            return ele;
        }
    }
    public static void main(String args[]) {
        Queue q = new Queue();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);
        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.dequeue();
        }
        System.out.println(q.peek());
    }
}
