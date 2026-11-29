import java.util.*;
public class mergedsortinLL {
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
    
    private Node getmid(Node head){
        Node slow=head;
        Node fast=head.next;
        while(fast!=null&&fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    private Node merge(Node head1,Node head2){
        Node mergedLL=new Node(-1);
        Node temp=mergedLL;
        while(head1!=null&&head2!=null){
            if(head1.data<=head2.data)
            {
                temp.next=head1;
                head1=head1.next;
                temp=temp.next;
            }
            else{
                temp.next=head2;
                head2=head2.next;
                temp=temp.next;
            }
        }
        while(head1!=null){
            temp.next=head1;
            head1=head1.next;
            temp=temp.next;
        }
        while(head2!=null){
            temp.next=head2;
            head2=head2.next;
            temp=temp.next;
        }
        return mergedLL.next;
    }
    public Node mergesort(Node head)
    {
        if(head==null||head.next==null)
        {
            return head;
        }
        //find mid
        Node mid=getmid(head);
        //left and right MS
        Node righthead=mid.next;
        mid.next=null;
        Node newleft=mergesort(head);
        Node newright=mergesort(righthead);

        //merge
        return merge(newleft,newright);
    }
    public void addfirst(int data){
        Node newnode=new Node(data);
        size++;
        if(head==null){
            tail=head=newnode;
            return;
        }
        newnode.next=head;
        head=newnode;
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
    public static void main(String[] args) {
        mergedsortinLL ll=new mergedsortinLL();
        ll.addfirst(1);
        ll.addfirst(2);
        ll.addfirst(3);
        ll.addfirst(4);
        ll.addfirst(5);
        //5->4->3->2->1
        ll.print();
        ll.mergesort(head);
        ll.print();
    }
}
