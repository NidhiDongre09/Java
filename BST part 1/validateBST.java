public class validateBST {   //Another method leetcode:98(Using arraylist)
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
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.println("root.data");
        inorder(root.right);
    }

    public static boolean isValidBST(Node root,Node min,Node max) {
        if (root == null) {
            return true;
        }
        if (min != null && root.data <= min.data) {
            return false;
        }
        else if (max != null && root.data >= max.data) {
            return false;
        }
        return isValidBST(root.left, min, root) && isValidBST(root.right, root, max);
    }
    public static void main(String[] args) {
        // int values[] = { 8, 5, 3, 6, 10, 11, 14 };
        int values[] = { 1,1,1 };
        Node root = null;
        for (int i = 0; i < values.length; i++) {
            root = createbst(root, values[i]);
        }
        // inorder(root);
        // System.out.println();
        if (isValidBST(root, null, null)) {
            System.out.println("Valid BST");
        }
        else {
            System.out.println("Invalid BST");
        }
    }
}
