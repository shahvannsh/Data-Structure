//binary tree 

// moving the print statement before 2 visits 
import java.util.Scanner;

public class rec01 {

    static int[] a = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9,10,11,12,13,14,15,16,17,18,19};
    static int N = 20;

    public static void Search(int target) {
        for (int i = 0; i < N; i++) {
            if (a[i] > i/2) {
                if (target == a[i]) {
                System.out.println("Found " + target);
                return;
            }
        } else if(a[i] < i/2) {
                if (target == a[i]) {
                System.out.println("Found " + target);
                return;
            }
        } else if (a[i] == i/2) {
                if (target == a[i]) {
                System.out.println("Found " + target);
                return;
            }
        }
        else if(i!=a[i]){
            System.out.println("Not Found");
        }
    }
    }
    /*public static void visit(int i) {

        // Base Case
        if (i >= N) {
            return;
        }
        visit(2 * i + 1);
        System.out.print("Printed: " + a[i] + "\n"); 
        visit(2 * i + 2);
    }*/

    public static void main(String[] args) {
        //visit(0);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value to search: ");
        int target = sc.nextInt();  
        sc.close();
        Search(target);
    }

}