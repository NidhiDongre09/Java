import java.util.*;

public class decendprac {
    public static int dec(int n) {
        if (n == 1) {
            return 1;
        }
        System.out.print(n + " ");
        return dec(n - 1);
    }
    public static void inc(int n) {
        if (n == 1) {
            System.out.print(n + " ");
            return;
        }
        inc(n - 1);
        System.out.print(n+" ");
    }


    public static void main(String args[]) {
        System.out.print("Enter the maxnumber:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // System.out.println(dec(n));
        inc(n);
    }
}
