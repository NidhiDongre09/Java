public class linkedlist{
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static Node head;
    public static int size;
    public static Node tail;

    public void addmiddle(int index,int data)
    {
        if(index==0)
        {
            addfirst(data);
            return;
        }
        Node newnode=new Node(data);
        size++;
        Node temp=head;
        int i=0;
        while(i<index-1)
        {
           temp=temp.next;
           i++; 
        }
        newnode.next=temp.next;
        temp.next=newnode;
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
    public int remfirst()
    {
        if(head==null){
            System.out.println("ll is empty");
            return Integer.MAX_VALUE;
        }
        else if(size==1)
        {
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }
        int val=head.data;
        head=head.next;
        size--;
        return val;
    }
    public int remlast()
    {
        if(head==null){
            System.out.println("ll is empty");
            return Integer.MAX_VALUE;
        }
        else if(size==1)
        {
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }
        Node prev=head;
        for(int i=0;i<size-2;i++)
        {
            prev=prev.next;
        }
        int val=prev.next.data;
        prev.next=null;
        tail=prev;
        size--;
        return val;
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
    public int itrsearch(int key)
    {
        int i=0;
        Node temp=head;
        while(temp!=null)
        {
            if(temp.data==key)
            {
                return i;
            }
            else{
                temp=temp.next;
                i++;
            }
        }
        return -1;
    }
     public int helper(Node head,int key)
     {
        if(head==null)
        {
            return -1;
        }
         
        if(head.data==key)
        {
            return 0;
        }
        int index=helper(head.next,key);
        if(index==-1)
        {
            return-1;
        }
        return index+1;
     }
     public int recursivesearch(int key)
     {
       return helper(head,key);
     }
    public void revll(){
        Node prev=null;
        Node cur=head;
        Node next;
        while(cur!=null)
        {
            next=cur.next;
            cur.next=prev;
            prev=cur;
            cur=next;

        }
        head=prev;
    }
    public void remnthfromend(int n)
    {
        int size=0;
        Node temp=head;
        while(temp!=null)
        {
            temp=temp.next;
            size++;
        }
        if(n==size)
        {
           head=head.next;
           return; 
        }
        Node prev=head;
        for(int i=0;i<size-n;i++)
        {
            prev=prev.next;
        }
        prev.next=prev.next.next;
        return;

    }
    public Node findmid(Node head){
        Node slow=head;
        Node fast=head;
        while(fast!=null&&fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public boolean checkpalin(){
        if(head==null||head.next==null)
        {
            return true;
        }
        Node midnode=findmid(head);
        Node prev=null;
        Node cur=midnode;
        Node next;
        while(cur!=null)
        {
            next=cur.next;
            cur.next=prev;
            prev=cur;
            cur=next;

        }
        Node right=prev;
        Node left=head;
        while(right!=null){
            if(left.data!=right.data){
                return false;
            }
            left=left.next;
            right=right.next;
        }  
        return true;


    }
       public static void main(String args[]){
        linkedlist ll=new linkedlist();
        ll.addfirst(2);
        ll.addfirst(1);
        ll.addlast(3);
        ll.addlast(4);
        ll.print();
        ll.addmiddle(2, 0);
        ll.print();
        // System.out.println(ll.size);
        // ll.remfirst();
        // ll.print();
        // ll.remlast();
        // ll.print();
        // System.out.println(ll.itrsearch(4));
        // System.out.println(ll.recursivesearch(3));
        // ll.revll();
        // ll.print();
        // ll.remnthfromend(4);
        // System.out.println(ll.checkpalin());
        // ll.print();



    }
}