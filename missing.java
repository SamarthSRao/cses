import java.util.*;
import java.util.HashSet;
import java.util.Scanner;

public class missing {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < n - 1; i++) {
            set.add(sc.nextInt());
        }
        for (int i = 1; i <= n; i++) {
            if (!set.contains(i)) {
                System.out.println(i);
            }
        }
        sc.close();
    }
}
