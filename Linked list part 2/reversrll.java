import java.util.*;

public class reversrll{
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        } 
    }

    public static Node head;

    public Node reverseList(Node head) {
      Node curr = head;
    Node next = null;
            Node prev = null;
            while (curr != null) {
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            return prev;
        }

        public static void main(String args[])
        {
            head = new Node(1);
            head.next = new Node(2);
            head.next.next = new Node(3);
            head.next.next.next = new Node(4);
            reverseList(head);
            System.out.println();
        }
    }
}