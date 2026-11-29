public class delete {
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
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static Node delete(Node root, int delval) {
        if (root.data < delval) {
            root.right = delete(root.right, delval);
        } else if (root.data > delval) {
            root.left = delete(root.left, delval);
        } else {
            //case 1-leaf node
            if (root.left == null && root.right == null) {
                return null;//return null to leaf's parent 
            }
            //case 2 single child
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }
            //case 3-both children
            Node IS = findInorderSuccessor(root.right);
            root.data = IS.data;
            root.right = delete(root.right, IS.data);

        }
        return root;
    }
    
    public static Node findInorderSuccessor(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    public static void main(String args[]) {
        int val[] = { 8,5,3,1,4,6,10,11,14 };
        Node root = null;
        for (int i = 0; i < val.length; i++) {
            root=createbst(root, val[i]);
        }
        inorder(root);
        System.out.println();
        root = delete(root, 5);
        System.out.println();
        inorder(root);
    }
}


