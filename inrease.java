import java.util.Scanner;

public class inrease {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long prev = sc.nextLong();
        long totalmoves = 0;
        for (int i = 1; i < n; i++) {
            long current = sc.nextLong();
            if (current < prev) {
                totalmoves += (prev - current);
            } else {
                prev = current;
            }
        }
        System.out.println(totalmoves);
    }
}
