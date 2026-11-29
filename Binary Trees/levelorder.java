import java.util.*;
 public class levelorder {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class Binarytree {
        static int idx = -1;

        public static Node buildtree(int nodes[]) {
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }
            Node newnode = new Node(nodes[idx]);
            newnode.left = buildtree(nodes);
            newnode.right = buildtree(nodes);
            return newnode;
        }

        public static void levelorder(Node root) {
            if (root == null) {
                return;
            }
            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);
            while (!q.isEmpty()) {
                Node currnode = q.remove();
                if (currnode == null) {
                    System.out.println();
                    if (q.isEmpty()) {
                        break;
                    } else {
                        q.add(null);
                    }
                } else {
                    System.out.print(currnode.data + " ");
                    if (currnode.left != null) {
                        q.add(currnode.left);
                    }
                    if (currnode.right != null) {
                        q.add(currnode.right);
                    }
                }
            }
        }

        public static int height(Node root) {
            if (root == null) {
                return 0;
            }
            int lh = height(root.left);
            int rh = height(root.right);
            int maxheight = Math.max(lh, rh) + 1;
            return maxheight;

        }
        
        public static int countOfNodes(Node root) {
            if (root == null) {
                return 0;
            }
            int lcount = countOfNodes(root.left);
            int rcount = countOfNodes(root.right);
            int treecount = lcount + rcount + 1;
            return treecount;
        }

        public static int sumOfNodes(Node root) {
            if (root == null) {
                return 0;
            }
            int lsum = sumOfNodes(root.left);
            int rsum = sumOfNodes(root.right);
            int treesum = lsum + rsum + root.data;
            return treesum;
        }
  
        public static void main(String[] args) {
            int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
            Binarytree tree=new Binarytree();
            Node root = tree.buildtree(nodes);
            tree.levelorder(root);
            System.out.println(tree.height(root));
            System.out.println(tree.countOfNodes(root));
            System.out.println(tree.sumOfNodes(root));
        }        
    }
}
