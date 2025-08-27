import java.util.*;

public class Solution1 {
    static int B;
    static int H;
    static boolean flag;

    static {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter breadth B: ");
        B = scanner.nextInt();
        System.out.print("Enter height H: ");
        H = scanner.nextInt();

        if (B > 0 && H > 0) {
            flag = true;
        } else {
            flag = false;
            System.out.println("java.lang.Exception: Breadth and height must be positive");
        }
        scanner.close();
    }

    public static void main(String[] args) {
        if (flag) {
            int area = B * H;
            System.out.println("Area of parallelogram: " + area);
        }
    }
}
