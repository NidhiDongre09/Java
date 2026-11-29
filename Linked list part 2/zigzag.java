import java.util.*;
public class zigzag {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;
    public void zigzaglist(){
        //find mid
        Node slow=head;
        Node fast=head.next;
        while(fast!=null&&fast.next!=null){
            slow=slow.next;            
            fast=fast.next.next;        
        }
        Node mid=slow;
        
        //reverse 2nd half
        Node curr=mid.next;
        mid.next=null;
        Node prev=null;
        Node next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        Node left=head;
        Node right=prev; 
        Node nextL,nextR;
        //zig zag
        while(left!=null&&right!=null){
            nextL=left.next;
            left.next=right;
            nextR=right.next;
            right.next=nextL;

            left=nextL;
            right=nextR;
        }
    }
     public void print(){
        if(head==null){
            System.out.println("LL is empty!!");
        }
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }
    public void addlast(int data){
        Node newnode=new Node(data);
        size++;
        if(head==null){
            tail=head=newnode;
            return;
        }
        tail.next=newnode;
        tail=newnode;
        // newnode.next=null;
    }
    public static void main(String[] args) {
        zigzag ll=new zigzag();
        ll.addlast(1);
        ll.addlast(2);
        ll.addlast(3);
        ll.addlast(4);
        ll.addlast(5);
        ll.addlast(6);
        ll.print();
        ll.zigzaglist();
        ll.print();


    }
}
