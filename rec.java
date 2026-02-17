import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class rec {
    public static class Node {
        int val;
        Node left, right;
        public Node(int v) { val = v; }
    }

    static Node root = null;
    // Build a linked binary tree from user-provided level-order values
    public static void createTree(java.util.Scanner sc) {
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        if (n <= 0) { root = null; return; }
        int[] vals = new int[n];
        System.out.println("Enter " + n + " integer values (level order):");
        for (int i = 0; i < n; i++) vals[i] = sc.nextInt();
        Node[] nodes = new Node[n];
        for (int i = 0; i < n; i++) nodes[i] = new Node(vals[i]);
        for (int i = 0; i < n; i++) {
            int l = 2 * i + 1;
            int r = 2 * i + 2;
            if (l < n) nodes[i].left = nodes[l];
            if (r < n) nodes[i].right = nodes[r];
        }
        root = nodes[0];
    }

    public static void visit_post(Node node) {
        if (node == null) return;
        visit_post(node.left);
        visit_post(node.right);
        System.out.println("Printed: " + node.val);
    }

    public static void visit_in(Node node) {
        if (node == null) return;
        visit_in(node.left);
        System.out.println("Printed: " + node.val);
        visit_in(node.right);
    }

    public static void visit_pre(Node node) {
        if (node == null) return;
        System.out.println("Printed: " + node.val);
        visit_pre(node.left);
        visit_pre(node.right);
    }

    public static int Height(Node node) {
        if (node == null) return 0;
        int left = Height(node.left);
        int right = Height(node.right);
        return 1 + Math.max(left, right);
    }

    public static int countLeaves(Node node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return countLeaves(node.left) + countLeaves(node.right);
    }

    public static int countNodes(Node node) {
        if (node == null) return 0;
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    public static void displayLevelOrder(Node root) {
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }
        int h = Height(root);
        for (int i = 1; i <= h; i++) {
            printGivenLevel(root, i);
            System.out.println();
        }
    }

    public static void printGivenLevel(Node node, int level) {
        if (node == null) return;
        if (level == 1) System.out.print(node.val + " ");
        else if (level > 1) {
            printGivenLevel(node.left, level - 1);
            printGivenLevel(node.right, level - 1);
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("Menu:\n1. Create Tree\n2. Display the elements level-wise\n3. Inorder traversal\n4. Pre-order traversal\n5. Post-order traversal\n6. Height of tree\n7. Number of leaf nodes\n8. Number of nodes\n9.Enter the element you want to delete \n10.Enter the node you want to insert \n11. Check if tree is balanced \n12. Exit\nEnter your choice: ");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        createTree(sc);
                        System.out.println("Tree created successfully");
                        break;
                    case 2:
                        System.out.println("Tree elements:");
                        displayLevelOrder(root);
                        break;
                    case 3:
                        System.out.println("Inorder traversal:");
                        visit_in(root);
                        break;
                    case 4:
                        System.out.println("Pre-order traversal:");
                        visit_pre(root);
                        break;
                    case 5:
                        System.out.println("Post-order traversal:");
                        visit_post(root);
                        break;
                    case 6:
                        System.out.println("Height of tree: " + Height(root));
                        break;
                    case 7:
                        System.out.println("Number of leaf nodes: " + countLeaves(root));
                        break;
                    case 8:
                        System.out.println("Number of nodes: " + countNodes(root));
                        break;
                    case 12:
                        System.out.println("Exiting...");
                        running = false;
                        break;
                    case 9:
                        System.out.println("Enter the number of node which you want to delete");
                    case 10:
                        System.out.print("Enter value to insert: ");
                        int val = sc.nextInt();
                        if (root == null) {
                            root = new Node(val);
                        } else {
                            Queue<Node> q = new LinkedList<>();
                            q.add(root);
                            while (!q.isEmpty()) {
                                Node curr = q.remove();
                                if (curr.left == null) { curr.left = new Node(val); break; }
                                else q.add(curr.left);
                                if (curr.right == null) { curr.right = new Node(val); break; }
                                else q.add(curr.right);
                            }
                        }
                        System.out.println("Inserted: " + val);
                        break;
                    case 11:
                        int diff = Math.abs(countNodes(root.left) - countNodes(root.right));
                        if (diff <= 1) {
                            System.out.println("The Tree is balanced  :)");
                        }
                        else{
                            System.out.println("The tree is not balanced :(");
                        }
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            }
        }
    }
}