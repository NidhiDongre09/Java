public class mirrorBST {//leetcode 226 also called as invert tree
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

    public static Node createbst(Node root, int val) {
        if (root == null) {
            root = new Node(val);
            return root;
        }
        if (root.data > val) {
            root.left = createbst(root.left, val);
        } else {
            root.right = createbst(root.right, val);
        }
        return root;
    }

    public static Node mirror(Node root) {//O(n)
        if (root == null) {
            return null;
        }
        Node leftS = mirror(root.left);
        Node rightS = mirror(root.right);
        root.left = rightS;
        root.right = leftS;
        return root;
    }
    public static void inorder(Node root) {///you can use any traversal method
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    public static void main(String[] args) {
        int values[] = { 8, 5, 3, 6, 10, 11 };
        Node root = null;
        for (int i = 0; i < values.length; i++) {
            root = createbst(root, values[i]);
        }
        root = mirror(root);
        inorder(root);
        System.out.println();
        
    }
}
