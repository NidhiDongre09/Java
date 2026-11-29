public class bst {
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

    public static void inorder(Node root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    public static void main(String args[]) {
        // int val[] = { 5, 1, 3, 4, 2, 7 };
        int val[] = { 1, 2,3,4,5,6,7,8,9,10};
        Node root = null;
        for (int i = 0; i < val.length; i++) {
            root=createbst(root, val[i]);
        }
        inorder(root);
    }
}
