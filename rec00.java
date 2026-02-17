import java.util.Scanner;
public class rec00 {
    static int[] a = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
    static int N = 10;
    public static void visit_post(int i) {
        // Base Case
        if (i >= N) {
            return;
        }
        // visit left, right, then print
        visit_post(2 * i + 1);
        visit_post(2 * i + 2);
        System.out.print("Printed: " + a[i] + "\n");
    }
    public static void visit_in(int i) {
        // Base Case
        if (i >= N) {
            return;
        }
        // visit left, print, then right
        visit_in(2 * i + 1);
        System.out.print("Printed: " + a[i] + "\n");
        visit_in(2 * i + 2);
    }
    public static void visit_pre(int i) {
        // Base Case
        if (i >= N) {
            return;
        }
        // print, visit left, then right
        System.out.print("Printed: " + a[i] + "\n");
        visit_pre(2 * i + 1);
        visit_pre(2 * i + 2);
    }
    // Single Height method at class scope (recursive)
    public static int Height(int i) {
        if (i >= N) {
            return 0;
        }
        int left = Height(2 * i + 1);
        int right = Height(2 * i + 2);
        return 1 + Math.max(left, right);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
        System.out.println("Menu:\n1. Create Tree\n2.Display the elements level-wise\n3. Inorder traversal\n4. pre-order traversal\n5. post-order traversal\n6. Height of tree\n 7. Number of leaf nodes\n8. Number of nodes\n9. Exit\nEnter your choice: ");
        int ch;
        switch (sc.nextInt()) {
            case 1:
                System.out.println("Tree created successfully");
                break;
            case 2:
                System.out.println("Tree elements:");
                for (int i = 0; i < N; i++) {
                    System.out.print(a[i] + " ");
                }
                System.out.println();
                break;
            case 3:
                System.out.println("Inorder traversal:");
                visit_in(0);
                System.out.println();
                break;
            case 4:
                System.out.println("Pre-order traversal:");
                visit_pre(0);
                System.out.println();
                break;
            case 5:
                System.out.println("Post-order traversal:");
                visit_post(0);
                System.out.println();
                break;
            case 6:
                System.out.println("Height of tree: " + Height(0));
                break;
            case 7:
                System.out.println("Number of leaf nodes: " + (N + 1) / 2);
                break;
            case 8:
                System.out.println("Number of nodes: " + N);    
                break;
            case 9: 
                System.out.println("Exiting...");
                break;
            default:
                System.out.println("Invalid choice");
        }
        sc.close();
    }
    }
}