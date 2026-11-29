import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class bottomview {
    public static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    static class Info {
        Node node;
        int hd;

        public Info(Node node ,int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    public static void BottomView(Node root) {
        //Level Order
        Queue<Info> q = new LinkedList<>();
        HashMap<Integer, Node> map = new HashMap<>();
        int min = 0, max = 0;
        q.add(new Info(root, 0));
        while (!q.isEmpty()) {
            Info cur = q.remove();
            map.put(cur.hd, cur.node);
                    
            if (cur.node.left != null) {
                q.add(new Info(cur.node.left, cur.hd - 1));
                min = Math.min(min, cur.hd - 1);
            }
            if (cur.node.right != null) {
                q.add(new Info(cur.node.right, cur.hd + 1));
                max = Math.max(max, cur.hd + 1);
            }
                        
        }
        for (int i = min; i <= max; i++) {
            System.out.print(map.get(i).data + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Node root = new Node(1);
        // root.left=new Node(2);
        // root.right=new Node(3);
        // root.left.left=new Node(4);
        // root.left.right=new Node(5);
        // root.right.left=new Node(6);
        // root.right.right = new Node(7);
        Node root = new Node(1);
        root.left=new Node(2);
        root.right = new Node(3);
        root.left.right=new Node(4);
        root.left.right.right=new Node(5);
        root.left.right.right.right=new Node(6);

        BottomView(root);
    }
}
