//binary tree 
import java.util.Scanner;
// moving the print statement before 2 visits 
public class rec02 {

    static int[] a = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
    static int N = 10;

    /*public static void visit(int i) {

        // Base Case
        if (i >= N) {
            return;
        }

        visit(2 * i + 1);

        visit(2 * i + 2);
        System.out.print("Printed: " + a[i] + "\n"); 
    }*/
        public static void Search(int target) {
            for (int i = 0; i < N; i++) {
                if (a[i] > i/3) {
                    if (target == a[i]) {
                    System.out.println("Found " + target);
                    return;
                }
            } else if(a[i] > 2*i/3) {
                    if (target == a[i]) {
                    System.out.println("Found " + target);
                    return;
            }
            }else if(a[i] < i/3) {
                    if (target == a[i]) {
                    System.out.println("Found " + target);
                    return;
            }
            } else if (a[i] == i/3) {
                    if (target == a[i]) {
                    System.out.println("Found " + target);
                    return;
            }
        } else if (a[i] == 2*i/3) {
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

    public static void main(String[] args) {
        //visit(0);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value to search: ");
        int target = sc.nextInt();  
        sc.close();
        Search(target);
    }
}