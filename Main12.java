import java.util.*;

class Main12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 4;

        for (int i = 1; i <= n; i++) {

            char c = (char) (64 + i);

            // spaces
            for (int s = n - i; s > 0; s--) {
                System.out.print(" ");
            }

            // characters
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
